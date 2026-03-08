# 🏦 Pulse Banking

A modern online banking demo application built with **Spring Boot 4** and **React**.

## 🏗️ Architecture

This is a monorepo containing:

- **`backend/`** — Spring Boot 4 REST API (Java 21, PostgreSQL, Gradle)
- **`frontend/`** — React SPA (Vite, TailwindCSS)

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Node.js 20+
- PostgreSQL 16+

### Using Dev Container (Recommended)

1. Open in VS Code
2. Press `Cmd+Shift+P` → "Dev Containers: Reopen in Container"
3. Start the backend: `cd backend && ./gradlew bootRun`
4. Start the frontend: `cd frontend && npm run dev`

### Local Development

```bash
# Backend
cd backend
./gradlew bootRun

# Frontend (in another terminal)
cd frontend
npm install
npm run dev
```

### Access

| Service | URL |
|---------|-----|
| 🏦 Web App | http://localhost:5173 |
| 📡 API | http://localhost:8080/api |
| 📚 Swagger UI | http://localhost:8080/swagger-ui.html |

## 📡 API Endpoints

### Accounts
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/accounts` | List all accounts (paginated) |
| GET | `/api/accounts/{id}` | Get account details |
| POST | `/api/accounts` | Create account |
| PUT | `/api/accounts/{id}` | Update account |
| DELETE | `/api/accounts/{id}` | Deactivate account |

### Transactions
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/transactions` | List transactions (paginated) |
| GET | `/api/transactions/account/{id}` | Transactions for an account |
| POST | `/api/transactions/transfer` | Create a transfer |

### Dashboard
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dashboard/summary` | Dashboard summary |

## 🧪 Testing

```bash
cd backend
./gradlew test
```

## 📄 License

MIT
