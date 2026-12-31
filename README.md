# ClipURL

Shorten. Share. Track.

A full-stack URL shortener built with Angular, Spring Boot and PostgreSQL.

## Features

- Register and log in with JWT authentication
- Password reset by email
- Create short links with an optional label
- Activate, deactivate and delete your links
- Click counts recorded in the database

## Tech stack

| Layer | Technology |
|---|---|
| Frontend | Angular 21, Angular Material |
| Backend | Java 17, Spring Boot 4.1, Spring Security, Spring Data JPA |
| Database | PostgreSQL |

## Screenshots

![Login page](Screenshots/login.png)
![Dashboard](Screenshots/dashboard1.png)
![Empty dashboard](Screenshots/dashboard2.png)

## Prerequisites

- JDK 17 or newer
- Node.js 20.19+, 22.12+ or 24+
- PostgreSQL
- A Gmail account with an [app password](https://myaccount.google.com/apppasswords), used to send emails

## Setup

### 1. Clone the repository

```bash
git clone https://github.com/khushali04/ClipURL.git
cd ClipURL
```

### 2. Create the database

```bash
createdb -U postgres url-shortener
psql -U postgres -d url-shortener -f Database/schema.sql
```

### 3. Set environment variables

| Variable | Required | Description |
|---|---|---|
| `DB_URL` | No | Defaults to `jdbc:postgresql://localhost:5432/url-shortener` |
| `DB_USERNAME` | Yes | Database user |
| `DB_PASSWORD` | Yes | Database password |
| `MAIL_USERNAME` | Yes | Gmail address that sends the emails |
| `MAIL_PASSWORD` | Yes | Gmail app password |
| `JWT_SECRET` | Yes | Random string of at least 32 characters |
| `FRONTEND_URL` | No | Defaults to `http://localhost:4200` |
| `BASE_URL` | No | Public address used in short links, defaults to `http://localhost:8080` |

Windows PowerShell:

```powershell
$env:DB_USERNAME="postgres"
```

Linux or macOS:

```bash
export DB_USERNAME="postgres"
```

Set the other variables the same way.

### 4. Run the backend

In the same terminal:

```bash
cd Backend/url-shortener/url-shortener
./mvnw spring-boot:run
```

On Windows, use `.\mvnw.cmd spring-boot:run`. The backend runs on `http://localhost:8080`.

### 5. Run the frontend

In a new terminal, from the `ClipURL` folder:

```bash
cd Frontend/url-shortener-frontend
npm ci
npx ng serve
```

Open `http://localhost:4200`.

## API

| Method | Endpoint | Login needed | Purpose |
|---|---|---|---|
| POST | `/auth/register` | No | Create an account |
| POST | `/auth/login` | No | Get a token |
| POST | `/auth/forgot-password` | No | Email a reset link |
| POST | `/auth/reset-password` | No | Set a new password |
| GET | `/links/user` | Yes | List your links |
| POST | `/links/save` | Yes | Create a short link |
| PUT | `/links/toggleActive?id={id}` | Yes | Activate or deactivate |
| DELETE | `/links/remove?id={id}` | Yes | Delete a link |
| GET | `/{shortCode}` | No | Redirect to the original URL |

## License

[MIT](LICENSE)