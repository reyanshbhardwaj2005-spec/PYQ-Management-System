# PYQ Management System (backend)

## Environment variables
| Name | Value |
|---|---|
| DB_URL | jdbc:postgresql://<session-pooler-host>:5432/postgres |
| DB_USER | postgres.<project-ref> |
| DB_PASSWORD | database password |
| SUPABASE_URL | https://<project-ref>.supabase.co |
| SUPABASE_KEY | secret key (server only) |
| SUPABASE_BUCKET | pyqs (public bucket) |
| ADMIN_USERNAME / ADMIN_PASSWORD | choose your own |

## Upload a paper
    curl -u USER:PASSWORD https://YOUR-APP.onrender.com/api/admin/papers \
      -F file=@paper.pdf -F title="DBMS End Sem" -F semester=3 \
      -F academicYear=2026 -F branch=CSE -F examinationType=END_SEMESTER
