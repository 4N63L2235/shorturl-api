# ShortURL API

API REST para acortar enlaces y administrar las visitas recibidas por cada URL.

Proyecto desarrollado como parte de mi portafolio profesional Backend Java.

## Tecnologías utilizadas

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- Bean Validation
- MySQL
- Swagger / OpenAPI
- Maven

## Funcionalidades

- Crear enlaces cortos.
- Consultar los enlaces registrados.
- Consultar enlaces mediante su código.
- Redireccionar al destino original.
- Registrar el número de visitas de cada enlace.

## Requisitos

- Java JDK 21.
- MySQL 8 o superior.
- Maven.

## Configuración e instalación

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/4N63L2235/shorturl-api.git
   ```

2. Entrar al directorio:

   ```bash
   cd shorturl-api
   ```

3. Configurar las variables de entorno:

   - `DB_URL`: dirección de conexión a MySQL.
   - `DB_USERNAME`: usuario de MySQL.
   - `DB_PASSWORD`: contraseña de MySQL.

   La configuración predeterminada utiliza la base de datos `shorturl_db`.

4. Ejecutar el proyecto:

   ```bash
   mvn spring-boot:run
   ```

5. Abrir la documentación Swagger:

   http://localhost:8080/swagger-ui/index.html

## Endpoints principales

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/links` | Crear enlace corto |
| GET | `/api/links` | Consultar enlaces |
| GET | `/api/links/{code}` | Consultar enlace por código |
| GET | `/api/links/{code}/visit` | Registrar visita y redireccionar |

## Base de datos

MySQL almacena los enlaces registrados y su número de visitas.

La estructura se administra mediante Spring Data JPA e Hibernate.

## Autor

Desarrollado por **Ángel Adolfo Mis Cahuich**.

Proyecto de práctica profesional orientado al desarrollo Backend con Java y Spring Boot.