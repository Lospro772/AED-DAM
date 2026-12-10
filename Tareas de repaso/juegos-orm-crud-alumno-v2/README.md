# Examen JDBC · Catálogo de juegos de mesa

![Tablero, fichas y dados de un juego de mesa](img/portada-juegos.svg)

Completa una API REST con Spring Boot y JDBC sobre un catálogo SQLite. Implementa ocho operaciones: listado, consulta por ID, alta, actualización, borrado y tres búsquedas. En las búsquedas se evalúa que SQLite aplique los filtros, el orden y la selección.

## 1. Arranca el proyecto

```bash
mvn clean spring-boot:run
```

La ruta base es `http://localhost:8080/api/v1/juegos`. Swagger UI está en `http://localhost:8080/swagger-ui/index.html`. La base `data/juegos.sqlite3` contiene diez juegos iniciales. Los cuerpos de los métodos están pendientes de implementar.

Para restaurar los datos iniciales, detén la aplicación y copia el respaldo sobre la base activa. Este comando reemplaza la base activa y sus cambios.

```bash
cp data/juegos-backup.sqlite3 data/juegos.sqlite3
```

También puedes reconstruir la tabla con `sqlite3 data/juegos.sqlite3 < data/juegos-inicial.sql`.

## 2. Contrato HTTP

Las rutas de esta tabla son relativas a `/api/v1/juegos`. Usa un entero positivo para `id`. Los datos de respuesta se devuelven en JSON.

| Operación | Resultado esperado |
|---|---|
| `GET` en la ruta base | `200` con los juegos ordenados por ID ascendente. Si el catálogo está vacío, devuelve `[]`. |
| `GET /{id}` | `200` con el juego. `400` si el ID es inválido. `404` si el juego no existe. |
| `POST` en la ruta base | `201` con el juego guardado y su ID generado. `400` si el cuerpo es inválido. |
| `PUT /{id}` | `200` con el juego actualizado, conservando su ID. `400` si el ID o el cuerpo son inválidos. `404` si el juego no existe. |
| `DELETE /{id}` | `204` sin cuerpo. `400` si el ID es inválido. `404` si el juego no existe. |
| `GET /busquedas/nombre` | `200` con los juegos que coinciden o `[]`. `400` si el filtro falta o es inválido. |
| `GET /busquedas/categoria-y-duracion` | `200` con los juegos que coinciden o `[]`. `400` si falta un filtro o es inválido. |
| `GET /busquedas/mas-barato-para-grupo` | `200` con el juego elegido. `400` si falta un filtro o es inválido. `404` si ningún juego cumple los filtros. |

### Cuerpo del alta y la actualización

Envía `Content-Type: application/json`. Los seis campos de `JuegoRequest` son obligatorios en ambas operaciones. En el `PUT`, el ID de la URL identifica el juego y el cuerpo proporciona sus seis valores completos.

| Campo JSON | Valores válidos |
|---|---|
| `nombre` | Cadena de hasta 120 caracteres con al menos un carácter que no sea espacio en blanco. |
| `categoria` | Cadena de hasta 60 caracteres con al menos un carácter que no sea espacio en blanco. |
| `precioCentimos` | Entero de 0 a 1 000 000. |
| `minJugadores` | Entero de 1 a 20. |
| `maxJugadores` | Entero de 1 a 20 y mayor o igual que `minJugadores`. |
| `duracionMinutos` | Entero de 1 a 600. |

```json
{
  "nombre": "Misión Lunar revisada",
  "categoria": "Cooperativo",
  "precioCentimos": 2950,
  "minJugadores": 1,
  "maxJugadores": 4,
  "duracionMinutos": 50
}
```

### Juegos cuyo nombre contiene un texto

`GET /busquedas/nombre`

| Parámetro obligatorio | Valores válidos |
|---|---|
| `texto` | Cadena de hasta 120 caracteres con al menos un carácter que no sea espacio en blanco. |

Busca el texto como fragmento literal del nombre en cualquier posición. La comparación distingue mayúsculas, minúsculas y tildes. Los caracteres `%` y `_` se tratan como texto literal. Ordena el resultado por ID ascendente.

### Juegos por categoría y duración máxima

`GET /busquedas/categoria-y-duracion`

| Parámetro obligatorio | Valores válidos |
|---|---|
| `categoria` | Cadena de hasta 60 caracteres con al menos un carácter que no sea espacio en blanco. |
| `maxMinutos` | Entero de 1 a 600. |

Busca juegos de la categoría exacta cuya duración sea menor o igual que el máximo. Ordena por duración ascendente y, en caso de empate, por ID ascendente.

### Juego más barato para un grupo

`GET /busquedas/mas-barato-para-grupo`

| Parámetro obligatorio | Valores válidos |
|---|---|
| `jugadores` | Entero de 1 a 20. |
| `maxMinutos` | Entero de 1 a 600. |

Un juego admite al grupo si `minJugadores <= jugadores <= maxJugadores`. Entre los que admiten al grupo y tienen una duración menor o igual que el máximo, devuelve el de menor precio. Si hay empate, devuelve el de menor ID. La consulta debe entregar como máximo una fila.

## 3. Implementación

- **Componentes e inyección.** Registra el servicio con `@Service` y el repositorio con `@Repository`. Inyecta `IJuegoService` en el controlador e `IJuegoRepository` en el servicio mediante constructores.
- **Controlador.** Completa los ocho métodos de `JuegoJdbcController`. Delega en el servicio. Valida el ID y los parámetros de búsqueda. Aplica Bean Validation al cuerpo del alta y de la actualización, y valida también la relación entre el mínimo y el máximo de jugadores.
- **Servicio.** Completa los ocho métodos de `JuegoService` según `IJuegoService`. Delega en el repositorio. Al crear, usa el ID generado por SQLite para construir el juego de dominio mediante `JuegoDominioMapper`.
- **Repositorio.** Completa los ocho métodos de `JuegoJdbcRepository`. Usa `JdbcTemplate` o JDBC directo con `PreparedStatement`. Enlaza como parámetros los valores de entrada. Las consultas de búsqueda deben resolver en SQL el filtrado, la ordenación, los desempates y, cuando corresponda, el límite de filas. El listado también se ordena en SQL. Las escrituras deben persistir en SQLite.
- **Contratos de retorno.** Usa `List<Juego>` para el listado y las búsquedas múltiples. Usa `Optional<Juego>` para la consulta por ID, la actualización y la búsqueda individual. En el alta, el repositorio devuelve el ID generado como `long` y el servicio devuelve el juego completo. El borrado devuelve `true` si se eliminó una fila.
- **Conversiones.** Completa los métodos de `JuegoApiMapper`, `JuegoDominioMapper`, `JuegoEntityMapper` y `JuegoRowMapper`. Añade los siete getters de `Juego` y los siete de `JuegoEntity` que necesitan esas conversiones.
- **Documentación.** En Swagger/OpenAPI, documenta cada ruta, sus entradas, sus códigos y sus cuerpos de respuesta. En Javadoc, documenta la responsabilidad de `IJuegoService` e `IJuegoRepository` y los contratos de sus métodos, incluidos los resultados vacíos y el valor del borrado.

## 4. Casos de comprobación

Ejecuta los casos de búsqueda sobre los datos iniciales. Para comprobar alta, actualización y borrado en secuencia, usa el ID que devuelva el alta.

| Petición relativa | Resultado esperado |
|---|---|
| `GET` en la ruta base | `200` con los diez juegos, ordenados por ID del 1 al 10. |
| `GET /3` | `200` con **Misión Lunar**. |
| `GET /9999` | `404`. |
| `POST` con el cuerpo del ejemplo | `201` con el juego y su ID. Al consultar ese ID, aparecen los mismos datos. |
| `PUT /{id}` sobre el juego recién creado, cambiando su duración a 55 | `200`, mismo ID y duración de 55. Al consultar ese ID, se obtiene el juego actualizado. |
| `PUT /9999` con cuerpo válido | `404`. |
| `DELETE /{id}` sobre el juego creado | `204` sin cuerpo. Al consultar o repetir el borrado, `404`. |
| `GET /0`, `PUT /0` con cuerpo válido y `DELETE /0` | `400` en cada caso. |
| `POST` o `PUT` con mínimo de jugadores mayor que el máximo | `400`. |
| `GET /busquedas/nombre?texto=Bruma` | `200` con **1, 2, 8**, en ese orden. |
| `GET /busquedas/nombre?texto=bruma` | `200` con `[]`. |
| `GET /busquedas/nombre?texto=%25` | `200` con `[]`. El valor recibido es el carácter literal `%`. |
| `GET /busquedas/nombre?texto=%20` | `400`. El valor recibido es un espacio. |
| `GET /busquedas/categoria-y-duracion?categoria=Estrategia&maxMinutos=75` | `200` con **2, 8, 10, 1**, en ese orden. El juego **1** está justo en el límite. |
| `GET /busquedas/categoria-y-duracion?categoria=Infantil&maxMinutos=60` | `200` con `[]`. |
| `GET /busquedas/categoria-y-duracion?categoria=Estrategia&maxMinutos=0` | `400`. |
| `GET /busquedas/mas-barato-para-grupo?jugadores=3&maxMinutos=35` | `200` con el ID **6**, que empata en precio con el **9**. |
| `GET /busquedas/mas-barato-para-grupo?jugadores=6&maxMinutos=25` | `200` con el ID **6**, justo en el máximo de jugadores y duración. |
| `GET /busquedas/mas-barato-para-grupo?jugadores=5&maxMinutos=24` | `404`. |
| `GET /busquedas/mas-barato-para-grupo?jugadores=21&maxMinutos=35` | `400`. |

## 5. Rúbrica

### Funcionamiento · 8,50 puntos

| Operación | Criterios | Puntos |
|---|---|---:|
| Listado | Datos y respuesta `200` (0,25), orden ascendente por ID en SQL y lista vacía si procede (0,25). | 0,50 |
| Consulta por ID | Juego correcto y `200` (0,25), casos `400` y `404` (0,25). | 0,50 |
| Alta | Registro persistido en SQLite (0,50), respuesta `201` con el juego y su ID (0,25), validación (0,25). | 1,00 |
| Actualización | Cambios persistidos en SQLite para el mismo ID (0,50), respuesta `200` con los datos actualizados (0,50), casos `400` y `404` (0,25). | 1,25 |
| Borrado | Fila eliminada y respuesta `204` sin cuerpo (0,75), casos `400` y `404` (0,25). | 1,00 |
| Búsqueda por nombre | Coincidencia literal mediante un parámetro JDBC (0,75), orden en SQL (0,25), casos `400` y lista vacía (0,25). | 1,25 |
| Búsqueda por categoría y duración | Filtros parametrizados y límite inclusivo en SQL (0,75), orden y desempate en SQL (0,50), casos `400` y lista vacía (0,25). | 1,50 |
| Juego más barato para un grupo | Filtros parametrizados por jugadores y duración en SQL (0,75), selección por precio y desempate con una sola fila en SQL (0,50), casos `400` y `404` (0,25). | 1,50 |
| **Total** | **4,25 puntos corresponden a las tres búsquedas.** | **8,50** |

### Documentación · 1,50 puntos

Se comprueban tres elementos por operación: Swagger/OpenAPI, Javadoc en `IJuegoService` y Javadoc en `IJuegoRepository`. La nota de documentación es 1,50 multiplicado por el número de elementos correctos y dividido entre 24. Redondea la nota final a dos decimales.

## 6. Entrega

Entrega el proyecto Maven con el código fuente, la configuración, los datos iniciales y este README. Excluye la carpeta `target/`.
