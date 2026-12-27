# ⚙️ PYQ Management System: Backend

**REST API for searching, downloading and managing previous year question papers.**

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-6DB33F)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Supabase-4169E1)
![Docker](https://img.shields.io/badge/Docker-ready-2496ED)

## ✨ Features

- 🔍 Filtering by semester, branch, academic year and exam type using JPA Specifications
- 📤 PDF upload to Supabase Storage (up to 20 MB)
- 🔐 Admin APIs secured with HTTP Basic authentication
- 🚫 Duplicate paper detection
- ❤️ Health check that also verifies the database connection

## 🛠️ Tech Stack

Java 21, Spring Boot, Spring Data JPA, Spring Security, Bean Validation, PostgreSQL, Maven, Docker

## 📁 Structure

```
src/main/java/com/iiitsonepat/questionbank/
├── controller/      # REST endpoints
├── service/         # Business logic and file storage
├── repository/      # Database access
├── specification/   # Dynamic search filters
├── entity/          # JPA entities
├── dto/             # Request and response objects
├── config/          # Security and CORS
└── exception/       # Error handling
```

## 🔧 Environment Variables

| Variable | Description |
|---|---|
| `DB_URL` | `jdbc:postgresql://<session-pooler-host>:5432/postgres` |
| `DB_USER` | Database user |
| `DB_PASSWORD` | Database password |
| `SUPABASE_URL` | Supabase project URL |
| `SUPABASE_KEY` | Supabase secret key (never commit it) |
| `SUPABASE_BUCKET` | Public bucket name, defaults to `pyqs` |
| `ADMIN_USERNAME` | Admin login |
| `ADMIN_PASSWORD` | Admin password |

## 🚀 Run Locally

```bash
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

The API starts on `http://localhost:8080`.

## 🔌 API Reference

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| GET | `/health` | No | `200 OK` or `503 DOWN` |
| GET | `/api/public/papers/search` | No | Search with optional filters |
| GET | `/api/public/papers/{id}/download` | No | Download a paper |
| GET | `/api/public/papers/filters/{type}` | No | `academic-years`, `branches`, `examination-types`, `semesters` |
| GET | `/api/admin/papers` | Yes | List papers (paginated) |
| GET | `/api/admin/papers/{id}` | Yes | Paper details |
| POST | `/api/admin/papers` | Yes | Upload a paper |
| PUT | `/api/admin/papers/{id}` | Yes | Update a paper |
| DELETE | `/api/admin/papers/{id}` | Yes | Delete a paper |
| GET | `/api/admin/papers/{id}/download` | Yes | Download a paper |

## ☁️ Deploy on Render

Create a Web Service with **Root Directory** `backend` and language **Docker**, add the environment variables, and set the health check path to `/health`.
