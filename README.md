[README.md](https://github.com/user-attachments/files/27721492/README.md)
# 🎬 Netflix Polling API

> REST API built with Spring Boot that simulates an engagement measurement system for streaming series — inspired by a real business need at scale.

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=flat-square)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-336791?style=flat-square)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=flat-square)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Frontend-005F0F?style=flat-square)

---

## 🧩 The Problem

Netflix needs to measure how well new series connect with users during the first weeks after release. Without a structured feedback system, there is no reliable way to understand audience engagement or compare performance across titles.

**Key business requirements:**
- Users must be able to rate any series with a score from 1 to 5.
- Each user can only vote once per series — no duplicate ratings allowed.
- A dashboard must show average scores and total ratings per series, ordered by engagement.

---

## ✅ The Solution

A layered REST API that handles series catalog management, user registration, rating submission, and aggregated metrics — with a lightweight Thymeleaf frontend to demonstrate the full user experience.

**How duplicate votes are prevented (two layers of defense):**
1. The service layer checks `existsByUserIdAndSeriesId()` before saving and throws an exception if the user already rated that series.
2. A `uniqueConstraint` on `(user_id, series_id)` at the database level acts as a second barrier.

**How the dashboard works:**
A JPQL aggregation query groups all ratings by series, calculates `AVG(score)` and `COUNT(*)`, and returns the results ordered from highest to lowest average score.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.x |
| ORM | Spring Data JPA / Hibernate |
| Database | PostgreSQL 15 |
| Containerization | Docker Compose |
| Validation | Spring Validation (`@Valid`, `@Min`, `@Max`) |
| Boilerplate reduction | Lombok |
| Frontend | Thymeleaf |
| Build tool | Gradle |

---

## 🏗️ Architecture

Layered architecture following separation of concerns:

```
Controller → Service (interface + impl) → Repository → Entity
                ↑
            Mapper (Entity ↔ DTO)
                ↑
        GlobalExceptionHandler
```

**Package structure:**
```
src/main/java/com/proyect_netflix/
├── entity/          # User, Series, Rating
├── dto/             # Request/Response DTOs
├── mapper/          # Entity ↔ DTO transformation
├── repository/      # Spring Data JPA interfaces
├── service/         # Business logic (interface + impl)
├── controller/      # REST endpoints + Web (Thymeleaf)
└── exception/       # GlobalExceptionHandler
```

---

## 🗂️ Data Model

```
User ──< Rating >── Series
         score
         ratingDate
```

- A `User` can rate many `Series`
- A `Series` can be rated by many `Users`
- A `User` can only rate each `Series` once → enforced by unique constraint on `(user_id, series_id)`

---

## 🚀 Getting Started

### Prerequisites
- Java 21
- Docker Desktop
- Gradle

### 1. Clone the repository
```bash
git clone https://github.com/Edga-f-j/netflix-polling.git
cd netflix-polling
```

### 2. Configure application.properties
Copy the example file and fill in your values:
```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

### 3. Start the database
```bash
docker compose up -d
```

### 4. Run the application
```bash
./gradlew bootRun
```

The app will start on `http://localhost:8080` and automatically load 5 series and 3 users from `data.sql`.

---

## 📡 API Endpoints

### Series
| Method | URL | Description |
|---|---|---|
| GET | `/api/series` | List all series |
| GET | `/api/series/{id}` | Get series by ID |
| GET | `/api/series/genre/{genre}` | Filter by genre |
| POST | `/api/series` | Register a new series |
| DELETE | `/api/series/{id}` | Delete a series |

### Users
| Method | URL | Description |
|---|---|---|
| GET | `/api/users` | List all users |
| GET | `/api/users/{id}` | Get user by ID |
| POST | `/api/users` | Register a new user |

### Ratings
| Method | URL | Description |
|---|---|---|
| POST | `/api/ratings` | Submit a rating (score 1–5) |
| GET | `/api/ratings/dashboard` | Get aggregated metrics dashboard |

---

## 💡 Usage Examples

**Submit a rating:**
```json
POST /api/ratings
{
    "userId": 1,
    "seriesId": 2,
    "score": 4
}
```

**Response:**
```json
{
    "message": "Rating submitted successfully",
    "score": 4
}
```

**Dashboard response:**
```json
[
    { "seriesId": 1, "title": "Stranger Things", "averageScore": 4.3, "totalRatings": 3 },
    { "seriesId": 3, "title": "The Crown",        "averageScore": 3.8, "totalRatings": 2 }
]
```

**Duplicate vote attempt:**
```json
{
    "status": 400,
    "message": "User already rated this series",
    "timestamp": "2026-05-13T10:30:00"
}
```

---

## 🌐 Web Interface

A Thymeleaf frontend is available at:

| Page | URL |
|---|---|
| Series catalog | `http://localhost:8080/web/catalog` |
| Rate a series | `http://localhost:8080/web/rate/{id}` |
| Engagement dashboard | `http://localhost:8080/web/dashboard` |

---

## 👤 Author

**Edgar Fabián Jiménez**
[![GitHub](https://img.shields.io/badge/GitHub-Edga--f--j-181717?style=flat-square&logo=github)](https://github.com/Edga-f-j)

---

> ⚠️ *This project is fictional and for portfolio purposes only. It has no official relationship with Netflix.*
