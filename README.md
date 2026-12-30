# SkillRoute – Choose Your Path 🚀

SkillRoute is a full-stack web application designed to streamline skill-based employee and project allocation. It provides an interface for users and administrators to manage skills, view project requirements, and facilitate project matching.

## 🛠️ Tech Stack

**Frontend**
- Angular 20
- TypeScript
- HTML & CSS

**Backend**
- Java 24
- Spring Boot 3.5.3
- Maven
- Apache POI (Excel processing)

## 📁 Project Structure

```text
SkillRoute/
├── backend/       # Spring Boot application
├── frontend/      # Angular application
├── .gitignore
└── README.md
```

## ⚙️ Prerequisites

Make sure you have the following installed:

- Java 24
- Node.js and npm (compatible with Angular 20)
- Git

## 🚀 Running the Application

The frontend and backend must run simultaneously in two separate terminals.

### 1. Backend – Spring Boot

Open Terminal 1:

```bash
cd backend
./mvnw spring-boot:run
```

The backend will start at:

`http://localhost:8080`

### 2. Frontend – Angular

Open Terminal 2 from the project root:

```bash
cd frontend
npm install
npm start
```

The frontend will be available at:

`http://localhost:4200`

> `npm install` is required for the initial setup or whenever dependencies change. Subsequent runs can use `npm start` directly.

## 📊 Data Files

The application uses Excel workbooks for login, employee profile, and project data.

These workbooks are excluded from this repository for data privacy. Required workbooks must be placed locally under:

```text
backend/src/main/resources/excel/
```

Required filenames:

- `SkillRoute_login.xlsx`
- `SkillRoute_data.xlsx`
- `SkillRoute_projects.xlsx`

Use appropriate local or synthetic demo data.


**SkillRoute – Choose Your Path.**
