# Money Manager

A beginner-friendly full-stack personal finance tracker built with Spring Boot, React, and MySQL.

Users can register/login, add daily transactions (balance, income, expense), and view daily totals with a simple graph.

---

## Tech Stack

### Backend
- Spring Boot (REST API)
- Spring Security + JWT (authentication)
- Spring Data JPA + Hibernate (ORM)
- MySQL (database)
- Maven (build tool)

### Frontend
- React
- React Router
- Axios
- Bootstrap
- Vite

### Testing / Tools
- JUnit + Mockito (backend unit test)
- Postman (API testing)
- Git + GitHub
- VS Code / IntelliJ

---

## Features

- User registration and login
- JWT-based authentication
- Add transactions:
  - `BALANCE` (money added to wallet/account)
  - `INCOME` (money gained)
  - `EXPENSE` (money spent)
- List all transactions for logged-in user
- Daily summary:
  - Total expense
  - Total income
  - Total balance added
  - Net daily change
- Basic bar-graph style dashboard visualization

---

## Project Structure

```text
new/
  backend/   -> Spring Boot API
  frontend/  -> React app
  README.md
```

---

## Prerequisites

Install these first:

- Java 17+ (you are on JDK 21, which is fine)
- Maven
- Node.js LTS + npm
- MySQL Server

Check versions:

```bash
java -version
mvn -version
node -v
npm -v
mysql --version
```

---

## Backend Setup

### 1) Configure database and JWT

Open:

`backend/src/main/resources/application.properties`

Update these values:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/money_manager?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

app.jwt.secret=YOUR_LONG_SECRET_AT_LEAST_32_CHARACTERS
app.jwt.expiration-ms=86400000
```

### 2) Start backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs at:

`http://localhost:8080`

---

## Frontend Setup

### 1) Install dependencies

```bash
cd frontend
npm install
```

### 2) Start frontend

```bash
npm run dev
```

Frontend runs at:

`http://localhost:5173`

---

## How to Use

1. Open `http://localhost:5173`
2. Register a new account
3. Login
4. Add transactions from dashboard:
   - Choose type (`BALANCE`, `INCOME`, `EXPENSE`)
   - Add amount, category, note, date
5. View:
   - Daily summary cards
   - Graph bars
   - Recent transactions table

---

## API Reference

Base URL:

`http://localhost:8080/api`

### Auth Endpoints

#### Register
- `POST /auth/register`
- Body:

```json
{
  "fullName": "Rahul",
  "email": "rahul@example.com",
  "password": "rahul123"
}
```

#### Login
- `POST /auth/login`
- Body:

```json
{
  "email": "rahul@example.com",
  "password": "rahul123"
}
```

- Response includes:
  - `token`
  - `fullName`
  - `email`

### Transaction Endpoints (JWT required)

Use header:

`Authorization: Bearer <token>`

#### Add transaction
- `POST /transactions`
- Body:

```json
{
  "type": "EXPENSE",
  "amount": 250.0,
  "category": "Food",
  "note": "Lunch",
  "transactionDate": "2026-04-20"
}
```

#### Get all transactions
- `GET /transactions`

#### Get daily summary
- `GET /transactions/summary/daily`
- Optional query param:
  - `date=YYYY-MM-DD`

Example:

`GET /transactions/summary/daily?date=2026-04-20`

---

## Database Schema (Concept)

### `users`
- `id` (PK)
- `email` (unique)
- `password` (bcrypt hash)
- `full_name`

### `transactions`
- `id` (PK)
- `type` (`EXPENSE`, `INCOME`, `BALANCE`)
- `amount`
- `category`
- `note`
- `transaction_date`
- `created_at`
- `user_id` (FK -> users.id)

Data is auto-created/updated by Hibernate because:

`spring.jpa.hibernate.ddl-auto=update`

---

## Testing

### Backend Unit Test

Run:

```bash
cd backend
mvn test
```

Includes sample test:

`TransactionServiceTest` (JUnit + Mockito)

### API Testing with Postman

1. Register
2. Login
3. Copy JWT token from login response
4. Add `Authorization: Bearer <token>` in protected requests
5. Test transactions and summary endpoints

---

## Troubleshooting

### 1) `mvn` not recognized
- Maven is not installed or not in PATH.
- Install Maven and restart terminal/VS Code.

### 2) App logs in but does not show dashboard data
- Ensure backend is running on `8080`
- Ensure frontend is running on `5173`
- Re-login after clearing browser local storage (`token`, `fullName`)

### 3) MySQL access denied
- Check username/password in `application.properties`
- Confirm MySQL service is running

### 4) 401 Unauthorized on API
- JWT missing/expired
- Login again and use fresh token

### 5) Port already in use
- Change backend port in `application.properties`:
  - `server.port=8081`

---

## Security Notes (Beginner Level)

- Passwords are stored as bcrypt hash (not plain text)
- JWT secret should be strong and private
- Do not commit real DB password or JWT secret to public GitHub

---

## Future Improvements

- Monthly reports and filters
- Category-wise pie chart
- Edit/Delete transactions
- Export CSV/PDF
- Validation and better error UI
- Docker setup

---

## License

For learning and educational use.

