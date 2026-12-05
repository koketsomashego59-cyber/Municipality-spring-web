# Municipality Spring Web

Smart Municipal Service Management System built with Spring Boot, JSP/Servlets, Spring Data JPA, and MySQL (with an embedded H2 demo profile and Docker support).

## Prerequisites (for local non-Docker runs)

- **Java JDK 17 or newer** (`java -version`)
- **MySQL 8+** *(optional — use the `h2` profile or Docker if MySQL is not installed)*
- Maven is **not** required globally; the project includes the Maven Wrapper (`mvnw` / `mvnw.cmd`).

---

## Deploy Live for Recruiters (Render — Free, No Credit Card)

This repository includes [`Dockerfile`](Dockerfile) and [`render.yaml`](render.yaml) configured for Render:

1. Sign in at https://render.com with your GitHub account.
2. Click **New** → **Web Service** and select `koketsomashego59-cyber/Municipality-spring-web`.
3. Set **Language / Runtime** to **Docker** (leave Branch as `main` and Dockerfile Path as `Dockerfile`).
4. Choose the **Free** instance type and click **Create Web Service**.  
   *(The container automatically runs with `SPRING_PROFILES_ACTIVE=h2`, `APP_OPEN_BROWSER=false`, `$PORT`, and pre-seeds the 4 sample records on startup.)*
5. Share the generated `https://...onrender.com` URL on your CV and here in the README.  
   *(Note: Free Render services sleep after ~15 minutes of inactivity, so the first visit after idle takes ~30–60 seconds to wake up.)*

---

## Run with Docker Locally

### Standalone Demo Container (No MySQL Needed)
```bash
docker build -t municipality-spring-web .
docker run --rm -p 9124:9124 municipality-spring-web
```
Open http://localhost:9124/

### Full Stack Container (App + MySQL 8 Pre-Seeded)
```bash
docker compose up --build
```
Open http://localhost:9124/

---

## Quick Start (Without Docker)

### Option A: Run with Local MySQL
1. *(Optional)* Run [`db/Municipal Database.sql`](db/Municipal%20Database.sql) in MySQL to create `municipalsystem` and sample rows.  
   *(If skipped, the app creates the database and table automatically on startup when MySQL is running.)*
2. Set your MySQL credentials if they differ from the defaults (`root` / `2005`):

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

### Option B: Run Without MySQL (Embedded H2 Database)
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
| `PORT` / `SERVER_PORT` | `9124` | HTTP port (`PORT` takes precedence for cloud hosts) |
| `SPRING_PROFILES_ACTIVE` | *(default MySQL)* | Set to `h2` for zero-config embedded database + sample data |
| `DB_URL` | `jdbc:mysql://localhost:3306/municipalsystem?...` | JDBC connection URL |
| `DB_USERNAME` | `root` | Database username |
| `DB_PASSWORD` | `2005` | Database password |
| `APP_OPEN_BROWSER` | `true` | Auto-open `http://localhost:9124/` on startup (`false` in containers) |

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
