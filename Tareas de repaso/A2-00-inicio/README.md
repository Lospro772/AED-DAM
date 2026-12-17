# PIXEL PLAY · A2-00-inicio

API abierta, únicamente para laboratorio local.

**Solo aula local:** no publicar ni utilizar credenciales reales.

## Arranque

Java 21 y Maven 3.9. Desde este directorio:

```bash
mvn spring-boot:run
```

Swagger: http://localhost:8080/swagger-ui/index.html

Sin Authorize: GET y POST disponibles. Crea y borra solo un juego de prueba; reinicia para restaurar el catálogo en memoria.

Para detener, Ctrl+C. Cierra la autorización de Swagger al cambiar de etapa y no ejecutes dos proyectos en el mismo puerto. El perfil por defecto es `memoria` para juegos; `csv`, `json`, `xml`, `jdbc` y `jpa` se mantienen.

```bash
mvn test
```

Los ejemplos de seguridad de las etapas iniciales son deliberadamente parciales, no aptos para producción. La versión final exige JWT incluso para GET.
