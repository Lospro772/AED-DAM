# Práctica · API REST de juegos de mesa con JDBC y SQLite

Desarrolla un catálogo de juegos de mesa. Implementa un CRUD básico y cinco búsquedas adicionales sobre una única tabla. Se evalúa el uso de JDBC, y la construcción del servicio.

## 1. Configuración y datos de partida

El proyecto incluye `data/juegos.sqlite3`. Para crear una base nueva a partir del fichero `data/juegos-inicial.sql`, ejecuta estos comandos desde el directorio de `pom.xml`. Usa SQLite 3.37 o posterior si creas la base con el cliente de terminal.

```bash
mkdir -p data
sqlite3 data/juegos-nueva.sqlite3 < data/juegos-inicial.sql
```

El comando crea un fichero independiente. La aplicación sigue usando `data/juegos.sqlite3`. Contiene la tabla `juegos` y ocho registros de partida. La categoría se guarda como texto en la misma tabla..

> **Realiza la conexión a la base de datos de la forma que consideres oportuna**.

Construye el proyecto y arranca con `mvn clean spring-boot:run`.

## 2. Arquitectura y tipos Java

| Paquete bajo `ies.puesto.juegos` | Tipo Java | Nombre y responsabilidad |
|---|---|---|
| Raíz | `class` | `JuegosApplication` arranca Spring Boot. |
| `controller` | `class` | `JuegoJdbcController` valida entradas, llama al servicio y decide la respuesta HTTP. |
| `controller.api` | `record` | `JuegoRequest` para POST y PUT, `JuegoResponse` para las respuestas individuales y de lista, y `ResumenCategoriaResponse` para la búsqueda agrupada. |
| `mapper` | `class` | `JuegoApiMapper` convierte `JuegoRequest` en `DatosJuego` y los resultados de dominio en respuestas HTTP JSON. |
| `service` | `interface` | `IJuegoService` define el contrato de servicio que usa el controlador. |
| `service` | `class` | `JuegoService` implementa `IJuegoService`, coordina las operaciones y depende de `JuegoRepository`. |
| `model` | `record` | `DatosJuego` lleva los datos validados para crear o editar. El ID de edición se recibe como argumento separado. |
| `mapper` | `class` | `JuegoDominioMapper` convierte `DatosJuego` en `NuevoJuego` para el alta, o en `Juego` con el ID de la ruta para la edición. |
| `model` | `class` | `Juego` representa un juego identificado. Completa el constructor y los getters. Los atributos deben quedar como `private final`. |
| `model` | `record` | `NuevoJuego` representa un alta pendiente de identificar. Usa los seis nombres y tipos editables del dominio. |
| `model` | `record` | `ResumenCategoria(String genero, long totalJuegos)` representa una proyección de lectura. |
| `repository` | `interface` | `JuegoRepository` define las operaciones y devuelve tipos de dominio. |
| `repository` | `class` | `JuegoJdbcRepository` implementa el contrato con `JdbcTemplate`. |
| `repository.entity` | `class` | `JuegoEntity` representa una fila SQLite. Usa atributos `private final`, constructor completo y getters. |
| `mapper` | `class` | `JuegoRowMapper` convierte `ResultSet` en `JuegoEntity`. `JuegoEntityMapper` convierte `JuegoEntity` en `Juego`. `ResumenCategoriaRowMapper` convierte la fila agrupada en `ResumenCategoria`. |

Usa `@Service/@Respository/...`. El controlador es una clase concreta que depende de `IJuegoService`. El servicio depende de la interfaz `JuegoRepository`. Mantén los paquetes de la plantilla. Como `mapper` y `repository` son paquetes distintos, ajusta la visibilidad de las clases y métodos JDBC que el repositorio utiliza. En `JuegoEntityMapper`, coordina el acceso a `toDomain` con su constructor o con una llamada estática. Mantén los tipos HTTP en el controlador y las consultas SQL en el repositorio. La interfaz del repositorio usa tipos de dominio, como `NuevoJuego` para el alta y `Juego` para devolver el registro con su identificador generado. Completa `JuegoRowMapper` y `ResumenCategoriaRowMapper` como implementaciones de `RowMapper<T>`. Ambos métodos `mapRow` reciben un `ResultSet` y un `int rowNum`.

### Correspondencia de los campos

| Dato | API | Entrada al servicio · `DatosJuego` | Dominio · `Juego` | Persistencia · `JuegoEntity` | SQLite |
|---|---|---|---|---|---|
| Identificador | `id` | — | `identificador` | `idFila` | `id` |
| Nombre | `nombre` | `nombreSolicitado` | `titulo` | `nombreFila` | `nombre` |
| Categoría | `categoria` | `categoriaSolicitada` | `genero` | `categoriaFila` | `categoria` |
| Precio | `precioCentimos` | `precioSolicitado` | `costeEnCentimos` | `precioFila` | `precio_centimos` |
| Mínimo de jugadores | `minJugadores` | `minJugadoresSolicitado` | `jugadoresMinimos` | `minJugadoresFila` | `min_jugadores` |
| Máximo de jugadores | `maxJugadores` | `maxJugadoresSolicitado` | `jugadoresMaximos` | `maxJugadoresFila` | `max_jugadores` |
| Duración | `duracionMinutos` | `duracionSolicitada` | `minutosDePartida` | `duracionFila` | `duracion_minutos` |

`JuegoRequest` contiene los seis campos editables. Usa `String` para nombre y categoría e `Integer` para los cuatro campos numéricos, con validación de presencia. En `DatosJuego`, `NuevoJuego`, `Juego`, `JuegoEntity` y `JuegoResponse` usa `int` para esos cuatro campos y `long` para el ID donde corresponda. En la consulta agrupada, usa los alias SQL `categoria` y `total_juegos` y devuélvelos en JSON como `ResumenCategoriaResponse(String categoria, long cantidad)`.

Los atributos de cada representación describen datos presentes. Usa `Optional<Juego>` como **retorno** de los métodos que pueden encontrar un único juego. Usa `List<Juego>` para consultas de varios juegos y `List<ResumenCategoria>` para la consulta agrupada. Representa la ausencia con `Optional.empty()` o una lista vacía, según el contrato.

## 3. CRUD básico

La ruta base es `/api/v1/juegos`. Todas las rutas de las tablas son relativas a esa base.

| HTTP | Método de `JuegoRepository` | Respuesta |
|---|---|---|
| `GET` en la raíz | `List<Juego> listar()` | `200` con un array ordenado por ID ascendente. |
| `GET /{id}` | `Optional<Juego> buscarPorId(long id)` | `200` con el juego o `404`. |
| `POST` en la raíz | `Juego crear(NuevoJuego juego)` | `201` con el juego y cabecera `Location` que apunta a su recurso. |
| `PUT /{id}` | `boolean actualizar(Juego juego)` | `200` con el juego actualizado o `404`. El servicio devuelve `Optional<Juego>` según el resultado. |
| `DELETE /{id}` | `boolean eliminar(long id)` | `204` sin cuerpo o `404`. |

En el alta, deja que SQLite genere el ID y recupéralo como parte de la operación. En el PUT, toma el ID de la URL. Un PUT con un ID inexistente devuelve `404` y deja el catálogo igual. En las escrituras sobre un ID concreto, comprueba el número de filas afectadas.

Valida nombre y categoría obligatorios y no blancos, con máximos de 120 y 60 caracteres, respectivamente. Valida precio entre 0 y 1 000 000 céntimos, jugadores entre 1 y 20, máximo de jugadores mayor o igual que mínimo y duración entre 1 y 600 minutos. Los identificadores de ruta deben ser positivos.

## 4. Cinco búsquedas SQL adicionales

Usa `JdbcTemplate` y parámetros enlazados. Resuelve en SQL los filtros, el orden, el límite de filas y la agrupación. Las búsquedas 1 a 4 reutilizan el mapeo de `Juego`. La quinta mapea el resultado agrupado.

| Nº | Ruta GET y parámetros | Método y retorno | Regla y orden |
|---|---|---|---|
| 1 | `/busquedas/por-nombre?texto=Bruma` | `List<Juego> buscarPorNombre(String texto)` | Coincidencia en cualquier posición del nombre. Orden por nombre e ID ascendentes. |
| 2 | `/busquedas/por-precio-y-duracion?desde=1500&hasta=2900&maxMinutos=45` | `List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos)` | Precio dentro del intervalo inclusivo y duración menor o igual que el máximo. Orden por precio e ID ascendentes. |
| 3 | `/busquedas/para-grupo?jugadores=5` | `List<Juego> buscarParaGrupo(int jugadores)` | El tamaño del grupo está dentro del intervalo de jugadores del juego, incluidos los extremos. Orden por duración e ID ascendentes. |
| 4 | `/busquedas/mas-corto?categoria=Estrategia` | `Optional<Juego> buscarMasCortoDeCategoria(String categoria)` | Coincidencia exacta de categoría. Orden por duración e ID ascendentes. La consulta recupera como máximo una fila. |
| 5 | `/busquedas/resumen-categorias?minimo=2` | `List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo)` | Agrupa por categoría y conserva las que tengan al menos ese número de juegos. Orden por cantidad descendente y categoría ascendente. |

Todos los parámetros indicados son obligatorios. Para la búsqueda por nombre usa texto no blanco de hasta 120 caracteres, sin `%` ni `_`. Las pruebas conservan la grafía de los datos. Para la categoría aplica los mismos requisitos de longitud y presencia del CRUD. Para precios, duración y jugadores aplica sus rangos del CRUD, con `desde <= hasta`. El mínimo de la consulta agrupada debe ser mayor o igual que 1.

Las respuestas de lista devuelven `200` con un array, incluido `[]`. La búsqueda del juego más corto devuelve `200` con un objeto o `404`. Los parámetros ausentes, los valores inválidos y los cuerpos inválidos devuelven `400`. Documenta las diez operaciones en Swagger con sus parámetros, cuerpos y estados.

## 5. Casos de comprobación

Se comprobará las consultas con pruebas de integración que llaman a la API contra SQLite. Usa los siguientes casos para revisar tu trabajo. No se piden pruebas automatizadas en la entrega.

| Operación con datos iniciales | Resultado esperado |
|---|---|
| `buscarPorNombre("Bruma")` | IDs `8, 1, 2` en ese orden. |
| `buscarPorNombre("Dragón")` | Lista vacía. La API devuelve `200` y `[]`. |
| `buscarPorPrecioYDuracion(1500, 2900, 45)` | IDs `6, 5, 7, 3`. Incluye los extremos de precio y la duración máxima. |
| `buscarParaGrupo(5)` | IDs `6, 7, 2, 4`. Los juegos 7 y 2 admiten cinco como máximo. |
| `buscarMasCortoDeCategoria("Estrategia")` | ID `2`. Empata en duración con el ID 8. |
| `buscarMasCortoDeCategoria("Infantil")` | `Optional.empty()`. La API devuelve `404`. |
| `buscarCategoriasConMinimoDeJuegos(2)` | `Estrategia → 3`, `Cooperativo → 2`, `Familiar → 2`. |
| `buscarCategoriasConMinimoDeJuegos(4)` | Lista vacía. |

Comprueba también un POST válido con ID generado y `Location`, un PUT sobre un ID ausente, un DELETE válido y una búsqueda con intervalo invertido que devuelva `400`. Revisa que la API conserva los siete campos y que un juego creado sigue disponible tras reiniciar contra el mismo fichero.

## Cómo verificar y entregar


```bash
mvn clean spring-boot:run
```

- Comprueba en Swagger UI (`http://localhost:8080/swagger-ui/index.html`) que están documentadas las diez operaciones.
- Puedes comprobar manualmente los casos del enunciado en Swagger.
- Verifica que un juego creado sigue disponible después de reiniciar contra el mismo fichero.

## Rúbrica de la práctica · 10 puntos

**El funcionamiento vale 9 puntos.** Se verifican los resultados llamando a la API contra una base SQLite de evaluación. Cada criterio funcional recorre controlador, servicio y repositorio. La revisión de la implementación por capas aporta el punto restante.

### Funcionamiento comprobado con pruebas de integración · 9 puntos

| Bloque | Caso | Puntos | Qué se comprueba |
|---|---|---:|---|
| CRUD | Listar | 0,50 | `200`, campos correctos y orden por ID. |
| CRUD | Consultar por ID | 0,50 | `200` con el juego solicitado y sus campos. |
| CRUD | Crear | 0,50 | `201`, ID generado, cabecera `Location` y juego accesible en esa URL. |
| CRUD | Actualizar | 0,50 | `200` y cambios guardados para el ID de la ruta. |
| CRUD | Eliminar | 0,50 | `204` sin cuerpo y fila eliminada. |
| Búsquedas | 1 · Nombre | 0,75 | Coincidencia parcial y orden por nombre e ID. |
| Búsquedas | 2 · Precio y duración | 1,00 | Ambos extremos de precio y la duración máxima se incluyen. Orden por precio e ID. |
| Búsquedas | 3 · Grupo | 1,00 | Compara el tamaño del grupo con el mínimo y el máximo de cada juego, incluidos ambos. Orden por duración e ID. |
| Búsquedas | 4 · Juego más corto | 1,00 | Devuelve un único juego de la categoría, con la duración mínima y el menor ID si hay empate. |
| Búsquedas | 5 · Resumen por categoría | 1,25 | Recuento por categoría, filtro por mínimo y orden por cantidad y categoría. |
| Casos transversales | Validación | 0,75 | `400` en cuerpos inválidos, parámetros ausentes o filtros fuera de rango. |
| Casos transversales | Resultados ausentes | 0,50 | `404` con `ProblemDetail` para un resultado individual ausente. `200` con `[]` para una consulta múltiple sin coincidencias. |
| Casos transversales | Persistencia tras reiniciar | 0,25 | Un juego creado sigue accesible al volver a arrancar con el mismo fichero SQLite. |

El CRUD suma **2,50 puntos**, las búsquedas **5,00 puntos** y los casos transversales **1,50 puntos**. Cada fila funcional puede tener varios casos. Su puntuación se reparte por igual entre los casos de esa fila. Los casos con datos se puntúan en el CRUD o en la búsqueda correspondiente. La validación y la ausencia se puntúan en sus propias filas.

### Revisión de la implementación por capas · 1 punto

| Capa | Puntos | Qué se revisa |
|---|---:|---|
| Persistencia | 0,50 | Realiza la conexión a la bbdd y resuelve las resuelve con SQL. |
| Servicio y dominio | 0,25 | `JuegoService` implementa `IJuegoService`, usa `JuegoRepository` y mantiene los modelos y los retornos de dominio. |
| API REST | 0,25 | El controlador concreto consume `IJuegoService` y usa DTO de la API para la entrada y la salida. |
