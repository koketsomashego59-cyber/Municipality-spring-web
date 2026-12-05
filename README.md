# Municipality Spring Web

A smart municipal service request management system for logging, viewing, updating, and deleting citizen service requests. The application combines a Spring Boot REST API with JSP and servlet-based web pages, and can use either MySQL or an embedded H2 database.

**Live demo:** https://municipality-spring-web.onrender.com/

## Features

- Submit municipal service requests through a JSP/Servlet interface
- View and delete existing requests
- Create, read, update, and delete requests through a REST API
- Support for Property Rates, Infrastructure, and Other request types
- MySQL support for persistent local and Docker deployments
- Embedded H2 database support for zero-configuration and Render deployments
- Docker and Docker Compose support
- Input validation and JSON error handling
- Integration tests covering REST and servlet/JDBC workflows

## Technology Stack

- Java 17
- Spring Boot 4
- Spring MVC and Spring Data JPA
- JSP, JSTL, and Jakarta Servlets
- Hibernate
- MySQL 8.4
- H2 database
- Maven Wrapper
- Docker and Docker Compose

## Project Structure

```text
src/main/java/
├── Controller/             Servlet request handling
├── JDBC/                   JDBC configuration and operations
├── Main/                   Spring Boot application entry point
├── Model/                  JPA service request entity
├── RepositoryInterface/    Spring Data repository
├── RESTcontroller/         REST API controller
├── ServiceClass/           Service and validation logic
├── View/                   JDBC-backed view operations
├── config/                 Web, datasource, and startup configuration
└── exception/              Custom exceptions and global handler

src/main/resources/         Application properties
src/main/webapp/            JSP pages and web configuration
src/test/java/              Integration tests
 db/                        MySQL initialization SQL
```

## Quick Start with H2

H2 is the simplest way to run the application locally. It stores data in `./data/municipalsystem`.

### Linux/macOS

```bash
chmod +x mvnw run.sh
./run.sh h2
```

### Windows

```bat
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=h2
```

Open:

- Web UI: http://localhost:9124/
- H2 console: http://localhost:9124/h2-console

For the H2 console, use:

```text
JDBC URL: jdbc:h2:file:./data/municipalsystem
Username: sa
Password:
```

## Running with MySQL

### Option 1: Docker Compose

From the repository root:

```bash
docker compose up --build
```

The Compose configuration starts:

- MySQL on host port `3306`
- The application on host port `9124`

Open http://localhost:9124/

To change the database password:

```bash
DB_PASSWORD=your_password docker compose up --build
```

Stop and remove containers:

```bash
docker compose down
```

Stop containers and delete persisted MySQL data:

```bash
docker compose down -v
```

### Option 2: Local MySQL

1. Install Java 17 and MySQL 8.
2. Create or initialize the `municipalsystem` database.
3. Start MySQL.
4. Optionally initialize the schema from `db/Municipal Database.sql`.
5. Run:

```bash
./mvnw spring-boot:run \
  -Dspring-boot.run.arguments="--DB_URL=jdbc:mysql://localhost:3306/municipalsystem?createDatabaseIfNotExist=true&sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=UTC --DB_USERNAME=root --DB_PASSWORD=2005"
```

Environment-variable form:

```bash
export DB_URL='jdbc:mysql://localhost:3306/municipalsystem?createDatabaseIfNotExist=true&sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=UTC'
export DB_USERNAME=root
export DB_PASSWORD=2005
export APP_OPEN_BROWSER=false
./mvnw spring-boot:run
```

## Web Pages

| Page | URL |
|---|---|
| Home | http://localhost:9124/ |
| Create request | http://localhost:9124/LogRequestServlet?action=new |
| View and delete requests | http://localhost:9124/LogRequestServlet |

## REST API

All REST endpoints are available under `/residents`.

### Get all requests

```http
GET /residents
```

### Get one request

```http
GET /residents/{id}
```

### Create a request

```http
POST /residents
Content-Type: application/json
```

```json
{
  "citizenFirstName": "Nico",
  "citizenLastName": "Mashego",
  "requestType": "Property Rates",
  "description": "Request information about outstanding property rates",
  "status": "Pending"
}

```

`status` is optional and defaults to `Pending`.

### Update a request

```http
PUT /residents/{id}
Content-Type: application/json
```

```json
{
  "citizenFirstName": "Nico",
  "citizenLastName": "Mashego",
  "requestType": "Infrastructure",
  "description": "Streetlight is not working",
  "status": "In Progress"
}

```

### Delete a request

```http
DELETE /residents/{id}
```

### Example with cURL

```bash
curl http://localhost:9124/residents

curl -X POST http://localhost:9124/residents \
  -H 'Content-Type: application/json' \
  -d '{"citizenFirstName":"Nico","citizenLastName":"Mashego","requestType":"Infrastructure","description":"Streetlight outage"}'
```

## Validation Rules

- Citizen first name, last name, request type, and description are required
- Request type must be `Property Rates`, `Infrastructure`, or `Other`
- First and last names are limited to 35 characters through the REST/service layer
- Servlet form names may contain letters, spaces, apostrophes, and hyphens
- Description is limited to 750 characters
- Status is limited to 15 characters

## Configuration

| Environment variable | Default | Purpose |
|---|---|---|
| `PORT` / `SERVER_PORT` | `9124` | HTTP server port |
| `SPRING_PROFILES_ACTIVE` | none | Use `h2` for the embedded database profile |
| `APP_OPEN_BROWSER` | `true` | Open the application in the browser after startup |
| `DB_URL` | Local MySQL URL | JDBC connection URL |
| `DB_USERNAME` | `root` | Database username |
| `DB_PASSWORD` | `2005` | Database password |

## Docker

Build and run the standalone container with the H2 profile:

```bash
docker build -t municipality-spring-web .
docker run --rm -p 9124:9124 municipality-spring-web
```

To persist H2 data from the container:

```bash
docker run --rm -p 9124:9124 -v municipality-data:/app/data municipality-spring-web
```

## Testing

Run the Maven test suite:

```bash
./mvnw test
```

On Windows:

```bat
mvnw.cmd test
```

The integration test runs against an in-memory H2 database and verifies REST API operations as well as servlet/JDBC form submission and listing.

## Render Deployment

The included `render.yaml` configures a Docker web service and enables the `h2` Spring profile. Render-compatible setup:

1. Push the repository to GitHub.
2. Create a new Render Web Service or Blueprint from this repository.
3. Set the runtime to Docker.
4. Use the `h2` profile and set `APP_OPEN_BROWSER=false`.

Because Render's free instances have ephemeral storage, H2 file data may be lost when the instance restarts. For persistent data, deploy with an externally managed MySQL database and configure `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.

## Build

Create an executable WAR:

```bash
./mvnw clean package
```

The packaged artifact is written to `target/MunicipalSystem-1.0-SNAPSHOT.war`.

## License

No license is currently specified. Add a license file before publishing this project for reuse or contribution.
