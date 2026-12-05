# Municipality Spring Web

Smart Municipal Service Management System built with Spring Boot, JSP/Servlets, Spring Data JPA, and MySQL (with an optional embedded H2 profile for machines without MySQL).

## Prerequisites

- **Java JDK 17 or newer** (`java -version`)
- **MySQL 8+** (optional — if MySQL is not installed on a machine, use the built-in `h2` profile below)
- Maven is **not** required globally; the project includes the Maven Wrapper (`mvnw` / `mvnw.cmd`).

---

## Quick Start

### Option A: Run with MySQL (Default)

1. *(Optional)* Run [`db/Municipal Database.sql`](db/Municipal%20Database.sql) in MySQL to create the `municipalsystem` database, `residents` table, and sample rows.  
   *(If you skip this step, the app automatically creates the database and table on startup as long as MySQL is running.)*
2. Configure your MySQL credentials if they differ from the defaults (`root` / `2005`):

   **Windows (PowerShell):**
   ```powershell
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="your_mysql_password"
   .\run.bat
   ```

   **macOS / Linux:**
   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=your_mysql_password
   chmod +x mvnw run.sh
   ./run.sh
   ```

   Or set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` (or edit `src/main/resources/application.properties`).

### Option B: Run Without MySQL (Embedded H2 Database)

Use the `h2` profile on any machine without installing or configuring MySQL (data is stored locally in `./data/`):

**Windows:**
```bat
run.bat h2
```

**macOS / Linux:**
```bash
chmod +x mvnw run.sh
./run.sh h2
```

Or run Maven directly on any OS:
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
```

---

## Configuration Environment Variables

| Variable | Default | Description |
| --- | --- | --- |
| `SERVER_PORT` | `9124` | HTTP port |
| `DB_URL` | `jdbc:mysql://localhost:3306/municipalsystem?...` | JDBC connection URL |
| `DB_USERNAME` | `root` | Database username |
| `DB_PASSWORD` | `2005` | Database password |
| `APP_OPEN_BROWSER` | `true` | Auto-open `http://localhost:9124/` on startup (`false` for headless servers) |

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
