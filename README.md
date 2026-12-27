# Employee Management System (EMS) – Microservices

[![CI](https://github.com/ArvindDangi07/EMPLOYEE_MANAGEMENT_SYSTEM_v1.0/actions/workflows/ci.yml/badge.svg)](https://github.com/ArvindDangi07/EMPLOYEE_MANAGEMENT_SYSTEM_v1.0/actions/workflows/ci.yml)

Backend for an employee management system built with **Spring Boot microservices**. It has an API Gateway with JWT validation, service discovery, circuit breakers, distributed tracing and one-command local setup with Docker Compose.

> This repository contains the backend only. A frontend can talk to it through the API Gateway (`http://localhost:9090`).

## Architecture

```mermaid
flowchart LR
    C["Client / Frontend"] --> GW["API Gateway :9090<br/>JWT validation + Circuit Breaker"]
    GW --> AUTH["Auth Service :8086"]
    GW --> EMP["Employee Service :8081"]
    GW --> DEP["Department Service :8082"]
    GW --> ORG["Organization Service :8083"]
    GW --> ATT["Attendance Service :8084"]
    GW --> PAY["Payroll Service :8085"]
    AUTH --> DB[("MySQL 8")]
    EMP --> DB
    DEP --> DB
    ORG --> DB
    ATT --> DB
    PAY --> DB
```

- Every service registers with **Eureka**; the gateway routes by service name (`lb://SERVICE-NAME`).
- Services call each other with **OpenFeign** (for example Payroll reads data from Employee and Attendance).
- Each service has its **own database** inside one MySQL server.
- Requests are traced across services with **Zipkin**.

## Tech stack

| Area | Technology |
|---|---|
| Language / framework | Java 21, Spring Boot 3.2, Spring Cloud 2023.0 |
| Gateway / discovery | Spring Cloud Gateway, Netflix Eureka |
| Security | Spring Security, JWT (jjwt), role-based access (`ADMIN`, `USER`) |
| Resilience | Resilience4j circuit breakers with fallbacks |
| Inter-service calls | Spring Cloud OpenFeign |
| Persistence | Spring Data JPA (Hibernate), MySQL 8 |
| Observability | Micrometer Tracing (Brave), Zipkin, Spring Boot Actuator |
| Build / run | Maven (wrapper included), Docker, Docker Compose, GitHub Actions |

## Services

| Service | Folder | Port | Database |
|---|---|---|---|
| Eureka Server | `Eureka-Server` | 8761 | – |
| API Gateway | `Api-Gateway` | 9090 | – |
| Auth Service | `Employee_Security` | 8086 | `securelogin` |
| Employee Service | `Employee` | 8081 | `employee_management_db` |
| Department Service | `Department` | 8082 | `department_db` |
| Organization Service | `Organization` | 8083 | `organization_db` |
| Attendance Service (leave, holidays) | `Attendance` | 8084 | `attendance_db` |
| Payroll Service | `Payroll` | 8085 | `payroll_db` |

With Docker Compose only the gateway (9090), Eureka (8761), Zipkin (9411) and MySQL (`127.0.0.1:3307`) are reachable from your machine. The business services are only reachable through the gateway.

## Run locally with Docker

**Prerequisites:** Docker Desktop, JDK 21 (or newer), Git. About 6 GB of RAM for Docker is recommended.

**1. Clone**

```bash
git clone https://github.com/ArvindDangi07/EMPLOYEE_MANAGEMENT_SYSTEM_v1.0.git
cd EMPLOYEE_MANAGEMENT_SYSTEM_v1.0
```

**2. Create your `.env`** (never commit it; it is in `.gitignore`)

```bash
cp .env.example .env        # Windows PowerShell: Copy-Item .env.example .env
```

Fill in the values (see [Configuration](#configuration)). To generate a JWT secret:

```bash
openssl rand -hex 32
```

```powershell
# PowerShell
$b = New-Object byte[] 32; [Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($b); ($b | ForEach-Object { $_.ToString("x2") }) -join ""
```

**3. Build the JARs**

```powershell
# PowerShell
foreach ($d in "Eureka-Server","Api-Gateway","Employee_Security","Employee","Department","Organization","Attendance","Payroll") {
  Push-Location $d; .\mvnw.cmd clean package -DskipTests; Pop-Location
}
```

```bash
# bash
for d in Eureka-Server Api-Gateway Employee_Security Employee Department Organization Attendance Payroll; do
  (cd "$d" && sh ./mvnw clean package -DskipTests)
done
```

**4. Start everything**

```bash
docker compose up -d --build
```

**5. Check it works** (give it 1-2 minutes)

- Eureka dashboard: <http://localhost:8761> (7 services should be registered)
- Zipkin: <http://localhost:9411>
- Gateway: <http://localhost:9090>

Stop everything with `docker compose down` (add `-v` only if you also want to delete the database data).

## Configuration

Secrets are never stored in the repository. They are read from environment variables, which Docker Compose takes from `.env`:

| Variable | Used by | Purpose |
|---|---|---|
| `DB_PASSWORD` | MySQL and all database services | MySQL root password |
| `JWT_SECRET` | API Gateway and Auth Service | Key for signing and verifying JWTs (at least 32 characters; both services must use the same value) |
| `MAIL_USERNAME` | Auth Service | Gmail address for password-reset emails (optional) |
| `MAIL_PASSWORD` | Auth Service | Gmail **App Password** (optional) |

## API quick start

Everything goes through the gateway on port 9090.

```bash
# 1. Register
curl -X POST http://localhost:9090/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test.user@example.com","phone":"9876543210","password":"Test@1234","role":"USER"}'

# 2. Log in and copy the token from the response
curl -X POST http://localhost:9090/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"test.user@example.com","password":"Test@1234"}'

# 3. Call a protected endpoint
curl http://localhost:9090/employee/user/get/1 -H "Authorization: Bearer <token>"
```

Password rules: at least 8 characters with an uppercase letter, a lowercase letter, a digit and one of `@$!%*?&`. Phone numbers are 10-digit Indian mobile numbers.

### Gateway routes

| Path | Service |
|---|---|
| `/auth/**` | Auth Service (`/auth/register` and `/auth/login` are public) |
| `/employee/**`, `/employees/**` | Employee Service |
| `/department/**` | Department Service |
| `/organization/**` | Organization Service |
| `/attendance/**`, `/holiday/**`, `/leave/**`, `/leave-type/**` | Attendance Service |
| `/payroll/**`, `/salary-structure/**` | Payroll Service |

Every route has a circuit breaker with a fallback response, so one failing service does not take the gateway down.

### Roles

| Role | Access |
|---|---|
| `ADMIN` | Admin endpoints (for example `/employee/admin/**`) and all user endpoints |
| `USER` | User endpoints (for example `/employee/user/**`) |

## Project structure

```
.
├── Api-Gateway/          # Spring Cloud Gateway, JWT validation, circuit breakers
├── Eureka-Server/        # Service discovery
├── Employee_Security/    # Auth service: register, login, JWT, password reset
├── Employee/             # Employees
├── Department/           # Departments
├── Organization/         # Organization details
├── Attendance/           # Attendance, leave, holidays
├── Payroll/              # Salary structure, payroll, payslips
├── docker-compose.yml    # Whole stack: MySQL, Zipkin, Eureka, gateway, 6 services
├── .env.example          # Template for required environment variables
└── .github/workflows/    # CI
```

## Roadmap

- [x] Dockerfiles and Docker Compose for the whole stack
- [x] Secrets moved out of the code into environment variables
- [x] CI build with GitHub Actions
- [ ] Unit and integration tests, run in CI
- [ ] Harden the auth endpoints (server-side role assignment, restrict user listing)
- [ ] Configurable password-reset link
- [ ] Deploy to a cloud server with HTTPS
- [ ] Frontend integration (CORS on the gateway)
- [ ] Kubernetes manifests



<img width="1920" height="1080" alt="Screenshot (251)" src="https://github.com/user-attachments/assets/dc85f1ab-717d-40fe-a71f-fef8faab5979" />
<img width="1920" height="1080" alt="Screenshot (255)" src="https://github.com/user-attachments/assets/cb6bba80-db29-4d5f-8be6-06580acbaeb6" />
<img width="1920" height="1080" alt="Screenshot (256)" src="https://github.com/user-attachments/assets/fea60f0a-5a2a-43a7-ba33-e8d29564a3e7" />
<img width="1920" height="1080" alt="Screenshot (260)" src="https://github.com/user-attachments/assets/6ec988df-010e-4a44-9f5f-dab5c63d93dc" />
<img width="1920" height="1080" alt="Screenshot (262)" src="https://github.com/user-attachments/assets/ba850d88-7583-4872-9ccc-11477f1f3d0a" />
<img width="1920" height="1080" alt="Screenshot (263)" src="https://github.com/user-attachments/assets/fdc19ae3-5e9f-48f3-8269-0a2568bb08df" />

## Author

**Arvind Dangi** – [GitHub](https://github.com/ArvindDangi07)

