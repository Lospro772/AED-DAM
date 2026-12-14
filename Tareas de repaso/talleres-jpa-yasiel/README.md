# Ejercicio de Spring Data JPA · Catálogo de talleres culturales

Un centro cultural ofrece talleres de cerámica, fotografía, grabado y encuadernación. Completa las ocho operaciones REST del catálogo con Spring Data JPA, Hibernate y SQLite. Las búsquedas permiten consultar los talleres y seleccionar el más barato que admite a un grupo y cabe en su tiempo disponible.

## 1. Arranca la plantilla

Usa Java 21 y Maven. Ejecuta los comandos desde la carpeta que contiene `pom.xml`.

```bash
mvn clean test-compile
mvn spring-boot:run
```

La API usa `http://localhost:8080/api/v1/talleres` y Swagger UI está en `/swagger-ui/index.html`. El esqueleto ya se puede arrancar. Las operaciones y conversiones marcadas como pendientes se completan durante el ejercicio.

La aplicación abre `data/talleres.sqlite3`. Hibernate usa el dialecto SQLite y accede al esquema suministrado. La opción `spring.jpa.hibernate.ddl-auto=none` evita que lo regenere al arrancar. Para restaurar los diez registros iniciales, detén la aplicación y copia el respaldo sobre la base de prácticas o ejecuta `sqlite3 data/talleres.sqlite3 < data/talleres-inicial.sql`. Ambas opciones sustituyen los datos modificados.

## 2. Contrato HTTP

Las rutas de esta tabla son relativas a `/api/v1/talleres`. Usa un entero positivo para `id`. Los datos de respuesta se devuelven en JSON.

| Operación | Resultado esperado |
|---|---|
| `GET` en la ruta base | `200` con los talleres ordenados por ID ascendente. Si el catálogo está vacío, devuelve `[]`. |
| `GET /{id}` | `200` con el taller. `400` si el ID es inválido. `404` si el taller no existe. |
| `POST` en la ruta base | `201` con el taller guardado y su ID generado. `400` si el cuerpo es inválido. |
| `PUT /{id}` | `200` con el taller actualizado, conservando su ID. `400` si el ID o el cuerpo son inválidos. `404` si el taller no existe. |
| `DELETE /{id}` | `204` sin cuerpo. `400` si el ID es inválido. `404` si el taller no existe. |
| `GET /busquedas/nombre` | `200` con los talleres que coinciden o `[]`. `400` si el filtro falta o es inválido. |
| `GET /busquedas/categoria-y-duracion` | `200` con los talleres que coinciden o `[]`. `400` si falta un filtro o es inválido. |
| `GET /busquedas/mas-barato-para-grupo` | `200` con el taller elegido. `400` si falta un filtro o es inválido. `404` si ningún taller cumple los filtros. |

### Cuerpo del alta y la actualización

Envía `Content-Type: application/json`. Los seis campos de `TallerRequest` son obligatorios en ambas operaciones. En el `PUT`, el ID de la URL identifica el taller y el cuerpo proporciona sus seis valores completos.

| Campo JSON | Valores válidos |
|---|---|
| `nombre` | Cadena de hasta 120 caracteres con al menos un carácter que no sea espacio en blanco. |
| `categoria` | Cadena de hasta 60 caracteres con al menos un carácter que no sea espacio en blanco. |
| `precioCentimos` | Precio del taller completo en céntimos. Entero de 0 a 1 000 000. |
| `minParticipantes` | Entero de 1 a 20. |
| `maxParticipantes` | Entero de 1 a 20 y mayor o igual que `minParticipantes`. |
| `duracionMinutos` | Entero de 1 a 600. |

```json
{
  "nombre": "Fotografía nocturna revisada",
  "categoria": "Fotografía",
  "precioCentimos": 2950,
  "minParticipantes": 1,
  "maxParticipantes": 4,
  "duracionMinutos": 50
}
```

### Talleres cuyo nombre contiene un texto

`GET /busquedas/nombre`

| Parámetro obligatorio | Valores válidos |
|---|---|
| `texto` | Cadena de hasta 120 caracteres con al menos un carácter que no sea espacio en blanco. |

Busca el texto como fragmento literal del nombre en cualquier posición. La comparación distingue mayúsculas, minúsculas y tildes. Los caracteres `%` y `_` se tratan como texto literal. Ordena el resultado por ID ascendente.

### Talleres por categoría y duración máxima

`GET /busquedas/categoria-y-duracion`

| Parámetro obligatorio | Valores válidos |
|---|---|
| `categoria` | Cadena de hasta 60 caracteres con al menos un carácter que no sea espacio en blanco. |
| `maxMinutos` | Entero de 1 a 600. |

Busca talleres de la categoría exacta cuya duración sea menor o igual que el máximo. Ordena por duración ascendente y, en caso de empate, por ID ascendente.

### Taller más barato para un grupo

`GET /busquedas/mas-barato-para-grupo`

| Parámetro obligatorio | Valores válidos |
|---|---|
| `participantes` | Entero de 1 a 20. |
| `maxMinutos` | Entero de 1 a 600. |

Un taller admite al grupo si alcanza el mínimo y no supera el máximo. Las dos comparaciones deben aplicarse en SQL. Entre los que admiten al grupo y tienen una duración menor o igual que el máximo, devuelve el de menor precio. Si hay empate, devuelve el de menor ID. La consulta debe entregar como máximo una fila.

## 3. Qué debes implementar

Usa **lower camelCase** para métodos, variables y nombres de pruebas. Las rutas, los campos JSON y las columnas SQL mantienen sus nombres.

| Paso | Archivos | Trabajo del alumnado |
| --- | --- | --- |
| 1. Entidad y conversiones | `TallerEntity`, `Taller`, `TallerApiMapper`, `TallerEntityMapper` y `TallerDominioMapper` | Revisa la entidad anotada y relaciona sus atributos con las columnas. Completa `actualizarDatos`, los accesores pendientes del dominio y las conversiones de petición, entidad, dominio y respuesta. Un taller nuevo llega a JPA con ID nulo. |
| 2. Consultas JPA | `TallerSpringDataRepository` | Sustituye los métodos `default` por declaraciones con `@Query` y parámetros enlazados. Resuelve en la base la búsqueda literal, los límites, la ordenación y el desempate. Declara el borrado con `@Modifying` para obtener el número de filas afectadas. |
| 3. Adaptador de persistencia | `TallerJpaRepository` | Implementa `ITallerRepository` usando Spring Data. Usa el ID generado por `save` y conserva el ID en una actualización. Carga la entidad, cambia sus datos dentro de una transacción de escritura y deja que Hibernate persista los cambios. La búsqueda individual solicita la primera página de tamaño 1. |
| 4. Servicio y controlador | `TallerService` y `TallerJpaController` | Completa las ocho operaciones. En el alta combina la clave de persistencia con los datos validados. Valida ID, filtros y cuerpo, incluido el intervalo de participantes. Traduce listas vacías a `200` con `[]` y ausencias individuales a `404`. El borrado válido responde `204` sin cuerpo. |
| 5. Documentación | Controlador e interfaces `ITallerService` e `ITallerRepository` | Describe las ocho rutas en OpenAPI y el significado de los parámetros y retornos en Javadoc. |

La entidad `TallerEntity` distingue un registro nuevo mediante `Long id` nulo y lleva `@GeneratedValue(strategy = GenerationType.IDENTITY)`. El `PUT` sobre un ID ausente devuelve `404` y deja la tabla igual. Conserva los demás registros al actualizar o borrar.

Para la búsqueda literal, revisa cómo expresar la posición de un fragmento en JPQL. Prueba letras con y sin tilde, mayúsculas, `%` y `_`. En una consulta JPQL se usan los nombres de atributos de Java. Por ejemplo, `duracionMinutos` es el atributo asociado a la columna `duracion_minutos`.

### Cómo se transforman los datos

El alta convierte el DTO a datos del dominio y prepara una entidad sin ID. Spring Data guarda esa entidad y Hibernate le asigna el ID generado en SQLite.

![Entrada del alta desde el JSON hasta una entidad persistida con JPA](img/alta-entrada.png)

El servicio usa el ID generado para crear el dominio. El controlador envía su representación JSON con el estado `201`.

![Salida del alta desde el ID generado hasta el JSON](img/alta-respuesta.png)

Al consultar, Hibernate materializa la entidad. Los mappers conservan los siete campos hasta que se construye la respuesta.

![Consulta desde una fila SQLite hasta el DTO de respuesta](img/lectura-entidad.png)

| Columna SQLite | Campo en `TallerEntity` | Campo en `Taller` | Campo JSON |
| --- | --- | --- | --- |
| `id` | `id` | `identificador` | `id` |
| `nombre` | `nombre` | `titulo` | `nombre` |
| `categoria` | `categoria` | `categoriaCultural` | `categoria` |
| `precio_centimos` | `precioCentimos` | `costeEnCentimos` | `precioCentimos` |
| `min_participantes` | `minParticipantes` | `participantesMinimos` | `minParticipantes` |
| `max_participantes` | `maxParticipantes` | `participantesMaximos` | `maxParticipantes` |
| `duracion_minutos` | `duracionMinutos` | `minutosDeSesion` | `duracionMinutos` |

## 4. Pruebas que debes superar

La suite incluye **52 casos**. La plantilla compila y los casos que llaman a operaciones pendientes fallan hasta que las completes. Puedes ejecutar un bloque al terminar cada capa.

| Bloque | Comando | Comprobaciones |
| --- | --- | --- |
| Mappers | `mvn "-Dtest=Taller*MapperTest" test` | Campos de entrada y salida, ID nulo en alta y conservación del ID en actualización. |
| Servicio | `mvn -Dtest=TallerServiceTest test` | Delegación, uso de la clave generada y tratamiento de ausencias. |
| Repositorio unitario | `mvn -Dtest=TallerJpaRepositoryUnitTest test` | Paginación de una fila, ID obtenido de `save` y número de filas eliminadas. |
| Integración JPA | `mvn -Dtest=TallerJpaRepositoryTest test` | Entidad y SQLite reales, consultas, orden, topes, escritura y actualización confirmada tras el commit. |
| Controlador MVC | `mvn -Dtest=TallerJpaControllerTest test` | JSON y estados `200`, `201`, `204`, `400` y `404`. |
| Flujo completo | `mvn -Dtest=TalleresApiTest test` | Alta, lectura, actualización y borrado con el ID real. Los rechazos conservan los datos. |
| Entrega final | `mvn clean verify` | Suite completa y empaquetado. |

Las pruebas de integración usan bases SQLite temporales. Las lecturas de comprobación son independientes de la transacción probada. Maven deja el detalle en `target/surefire-reports/`.

## 5. Casos de comprobación manual

Ejecuta los casos de búsqueda sobre los datos iniciales. Para comprobar alta, actualización y borrado en secuencia, usa el ID que devuelva el alta.

| Petición relativa | Resultado esperado |
|---|---|
| `GET` en la ruta base | `200` con los diez talleres, ordenados por ID del 1 al 10. |
| `GET /3` | `200` con **Fotografía nocturna**. |
| `GET /9999` | `404`. |
| `POST` con el cuerpo del ejemplo | `201` con el taller y su ID. Al consultar ese ID, aparecen los mismos datos. |
| `PUT /{id}` sobre el taller recién creado, cambiando su duración a 55 | `200`, mismo ID y duración de 55. Al consultar ese ID, se obtiene el taller actualizado. |
| `PUT /9999` con cuerpo válido | `404`. |
| `DELETE /{id}` sobre el taller creado | `204` sin cuerpo. Al consultar o repetir el borrado, `404`. |
| `GET /0`, `PUT /0` con cuerpo válido y `DELETE /0` | `400` en cada caso. |
| `POST` o `PUT` con mínimo de participantes mayor que el máximo | `400`. |
| `GET /busquedas/nombre?texto=Arcilla` | `200` con **1, 2, 5, 8**, en ese orden. |
| `GET /busquedas/nombre?texto=arcilla` | `200` con `[]`. |
| `GET /busquedas/nombre?texto=%25` | `200` con `[]`. El valor recibido es el carácter literal `%`. |
| `GET /busquedas/nombre?texto=%20` | `400`. El valor recibido es un espacio. |
| `GET /busquedas/categoria-y-duracion?categoria=Cerámica&maxMinutos=75` | `200` con **5, 2, 8, 10, 1**, en ese orden. El taller **1** está justo en el límite. |
| `GET /busquedas/categoria-y-duracion?categoria=Teatro&maxMinutos=60` | `200` con `[]`. |
| `GET /busquedas/categoria-y-duracion?categoria=Cerámica&maxMinutos=0` | `400`. |
| `GET /busquedas/mas-barato-para-grupo?participantes=3&maxMinutos=35` | `200` con el ID **6**, que empata en precio con el **9**. |
| `GET /busquedas/mas-barato-para-grupo?participantes=6&maxMinutos=25` | `200` con el ID **6**, justo en el máximo de participantes y duración. |
| `GET /busquedas/mas-barato-para-grupo?participantes=6&maxMinutos=60` | `200` con el ID **2**, que empata a 2.500 céntimos con el **8**. El **5** cuesta menos, pero admite como máximo cinco personas. |
| `GET /busquedas/mas-barato-para-grupo?participantes=5&maxMinutos=24` | `404`. |
| `GET /busquedas/mas-barato-para-grupo?participantes=21&maxMinutos=35` | `400`. |

## 6. Rúbrica

### Funcionamiento · 8,50 puntos

| Operación | Criterios | Puntos |
|---|---|---:|
| Listado | Datos y respuesta `200` (0,25), orden ascendente por ID desde el repositorio y lista vacía si procede (0,25). | 0,50 |
| Consulta por ID | Taller correcto y `200` (0,25), casos `400` y `404` (0,25). | 0,50 |
| Alta | Registro persistido en SQLite (0,50), respuesta `201` con el taller y su ID (0,25), validación (0,25). | 1,00 |
| Actualización | Cambios persistidos en SQLite para el mismo ID (0,50), respuesta `200` con los datos actualizados (0,50), casos `400` y `404` (0,25). | 1,25 |
| Borrado | Fila eliminada y respuesta `204` sin cuerpo (0,75), casos `400` y `404` (0,25). | 1,00 |
| Búsqueda por nombre | Coincidencia literal mediante un parámetro JPQL (0,75), orden desde el repositorio (0,25), casos `400` y lista vacía (0,25). | 1,25 |
| Búsqueda por categoría y duración | Filtros parametrizados y límite inclusivo en JPQL (0,75), orden y desempate en JPQL (0,50), casos `400` y lista vacía (0,25). | 1,50 |
| Taller más barato para un grupo | Filtros parametrizados por participantes y duración en SQL (0,75), selección por precio y desempate con una sola fila mediante paginación (0,50), casos `400` y `404` (0,25). | 1,50 |
| **Total** | **4,25 puntos corresponden a las tres búsquedas.** | **8,50** |

### Documentación · 1,50 puntos

Se comprueban tres elementos por operación: Swagger/OpenAPI, Javadoc en `ITallerService` y Javadoc en `ITallerRepository`. La nota de documentación se calcula multiplicando 1,50 por el número de elementos correctos y dividiendo entre 24. Redondea la nota final a dos decimales.

## 7. Entrega

Entrega el proyecto Maven con el código fuente, la configuración, los datos iniciales y este README. Excluye la carpeta `target/`.
