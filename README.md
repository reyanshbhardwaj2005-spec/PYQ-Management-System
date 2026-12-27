# 📚 PYQ Management System

**Find, read and download previous year question papers from your phone.**

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-6DB33F)
![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Supabase-4169E1)
![Docker](https://img.shields.io/badge/Docker-ready-2496ED)

An Android app backed by a Spring Boot REST API. Students filter question papers and open them in the app, while admins manage the collection through protected endpoints.

## ✨ Features

**Students**
- 🔍 Filter papers by semester, branch, academic year and exam type
- 👀 See a thumbnail preview of each paper
- 📖 Read PDFs inside the app
- ⬇️ Save papers to the phone

**Admins**
- 📤 Upload, update and delete papers
- 🔐 Admin APIs protected with HTTP Basic authentication
- 🚫 Duplicate detection for the same semester, year, branch and exam type

## 🏗️ Architecture

```mermaid
flowchart LR
    A[Android app] -->|HTTPS / REST| B[Spring Boot API]
    C[Admin client] -->|Basic Auth| B
    B -->|Paper details| D[(PostgreSQL)]
    B -->|PDF files| E[(Supabase Storage)]
    A -.->|Download via redirect| E
```

## 🛠️ Tech Stack

| Layer | Technologies |
|---|---|
| Android | Java, Retrofit, Gson, RecyclerView, Android PdfViewer, Material Components |
| Backend | Java 21, Spring Boot, Spring Data JPA, Spring Security, Bean Validation |
| Data | PostgreSQL and Storage on Supabase |
| Deployment | Docker, Render |

## 📁 Project Structure

```
PYQ-Management-System/
├── android/    # Android app
└── backend/    # Spring Boot REST API
```

## 🚀 Getting Started

### Prerequisites
- JDK 21
- Android Studio
- A Supabase project with a **public** storage bucket named `pyqs`

### Backend

Set these environment variables:

| Variable | Description |
|---|---|
| `DB_URL` | `jdbc:postgresql://<session-pooler-host>:5432/postgres` |
| `DB_USER` | Database user |
| `DB_PASSWORD` | Database password |
| `SUPABASE_URL` | Supabase project URL |
| `SUPABASE_KEY` | Supabase secret key (server only) |
| `SUPABASE_BUCKET` | Bucket name, defaults to `pyqs` |
| `ADMIN_USERNAME` | Admin login |
| `ADMIN_PASSWORD` | Admin password |

Then run:

```bash
cd backend
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

The API starts on `http://localhost:8080`.

### Android

1. Open the `android` folder in Android Studio.
2. Set `BASE_URL` in `utils/Constants.java` to your backend URL, ending with `/`.
3. For a local `http://` backend, set `android:usesCleartextTraffic="true"` in the manifest.
4. Run the app.

## 🔌 API Reference

### Public

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/public/papers/search` | Search by `semester`, `branch`, `academicYear`, `examinationType` (all optional) |
| GET | `/api/public/papers/{id}/download` | Download a paper |
| GET | `/api/public/papers/filters/academic-years` | Available years |
| GET | `/api/public/papers/filters/branches` | Available branches |
| GET | `/api/public/papers/filters/examination-types` | Exam types |
| GET | `/api/public/papers/filters/semesters` | Semesters |

### Admin (Basic Auth)

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/admin/papers` | List papers (paginated) |
| GET | `/api/admin/papers/{id}` | Paper details |
| POST | `/api/admin/papers` | Upload a paper |
| PUT | `/api/admin/papers/{id}` | Update a paper |
| DELETE | `/api/admin/papers/{id}` | Delete a paper |
| GET | `/api/admin/papers/{id}/download` | Download a paper |

### Example upload

```bash
curl -u USERNAME:PASSWORD http://localhost:8080/api/admin/papers \
  -F "file=@paper.pdf" \
  -F "title=DBMS End Semester" \
  -F "semester=3" \
  -F "academicYear=2026" \
  -F "branch=CSE" \
  -F "examinationType=END_SEMESTER"
```

**Branches:** `CSE`, `IT`, `DSA`, `AIML`  
**Exam types:** `MID_SEMESTER`, `END_SEMESTER`, `MAKEUP`, `QUIZ_1`, `QUIZ_2`, `PRACTICAL`

## 🗺️ Roadmap

- [ ] Subject-wise filtering
- [ ] Admin screens in the Android app

## 👤 Author

**Reyansh Bhardwaj**  
GitHub: [@reyanshbhardwaj2005-spec](https://github.com/reyanshbhardwaj2005-spec)
