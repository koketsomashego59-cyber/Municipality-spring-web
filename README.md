# Municipality Spring Web

Smart Municipal Service Management System built with Spring Boot, JSP/Servlets, Spring Data JPA, and MySQL (with an embedded H2 demo profile and Docker support).

## Prerequisites (for local non-Docker runs)

- **Java JDK 17 or newer** (`java -version`)
- **MySQL 8+** *(optional — use the `h2` profile or Docker if MySQL is not installed)*
- Maven is **not** required globally; the project includes the Maven Wrapper (`mvnw` / `mvnw.cmd`).

---

## Deploy Live for Recruiters (Render — Free, No Credit Card)

This repository includes [`Dockerfile`](Dockerfile) and [`render.yaml`](render.yaml) configured for Render:

---

## Endpoints

- **Web UI Home:** `http://localhost:9124/`
- **Log Request Form:** `http://localhost:9124/LogRequestServlet?action=new`
- **View / Delete Requests:** `http://localhost:9124/LogRequestServlet`
- **REST API:**
  - `GET /residents` — List all service requests
  - `GET /residents/{id}` — Get a single request by ID
  - `POST /residents` — Create a service request (`citizenFirstName`, `citizenLastName`, `requestType`, `description`, optional `status`)
  - `PUT /residents/{id}` — Update a service request
  - `DELETE /residents/{id}` — Delete a service request
