# 📚 Book Catalog Management Service

> A robust RESTful API built with **Spring Boot**, **Spring Data JPA**, and **PostgreSQL** for efficient book catalog management. This project demonstrates clean architecture, CRUD operations, exception handling, and database integration following industry best practices.

---

## ✨ Overview

The **Book Catalog Management Service** is a backend application that enables users to perform complete CRUD (Create, Read, Update, Delete) operations on a book catalog. It is designed using a layered architecture with REST APIs and persistent data storage using PostgreSQL.

---

## 🚀 Key Features

✔️ Create new book records

✔️ Retrieve all books

✔️ Search books by ID

✔️ Update existing book details

✔️ Delete books

✔️ Custom Exception Handling

✔️ RESTful API Design

✔️ Layered Architecture (Controller → Service → Repository)

✔️ PostgreSQL Database Integration

---

## 🛠️ Tech Stack

| Technology | Description |
|------------|-------------|
| ☕ Java 17 + | Programming Language |
| 🌱 Spring Boot | Backend Framework |
| 📦 Spring Data JPA | ORM Framework |
| 🐘 PostgreSQL | Relational Database |
| 📄 Maven | Build & Dependency Management |
| 🔗 REST API | API Development |

---

## 📂 Project Structure

```
Book-Catalog-Management-Service
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── controller
│   │   │   ├── service
│   │   │   ├── repository
│   │   │   ├── entity
│   │   │   ├── exception
│   │   │   └── BookCatalogManagementApplication.java
│   │   │
│   │   └── resources
│   │       └── application.properties
│   │
│   └── test
│
├── pom.xml
└── README.md
```

---

## 📦 Maven Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- PostgreSQL Driver
- Spring Boot DevTools
- Maven

---

## ⚙️ Prerequisites

Before running this project, make sure you have:

- Java 17+
- Maven
- PostgreSQL
- IntelliJ IDEA / Eclipse / Spring Tool Suite

---

## 🔧 Installation

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/arshali-dev/Book-Catalog-Management-Service.git
```

### 2️⃣ Navigate to the Project

```bash
cd Book-Catalog-Management-Service
```

### 3️⃣ Configure Database

Update your PostgreSQL configuration in:

```properties
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bookdb
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 4️⃣ Run the Application

```bash
mvn spring-boot:run
```

Application starts at:

```
http://localhost:8080
```

---

## 📡 REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/books` | Add a new book |
| GET | `/books` | Retrieve all books |
| GET | `/books/{id}` | Retrieve a book by ID |
| PUT | `/books/{id}` | Update a book |
| DELETE | `/books/{id}` | Delete a book |

> **Note:** Replace the endpoint paths if your project uses different mappings.

---

## 📈 Project Highlights

- Clean and maintainable layered architecture
- RESTful API development using Spring Boot
- Database operations using Spring Data JPA
- PostgreSQL integration
- Exception handling with custom exceptions
- Maven-based dependency management
- Easy to extend and maintain

---

## 🎯 Future Enhancements

- User Authentication & Authorization (Spring Security + JWT)
- API Documentation using Swagger/OpenAPI
- Pagination & Sorting
- Search & Filter APIs
- Docker Support
- Unit & Integration Testing
- CI/CD Pipeline

---

## 👨‍💻 Author

**Arsh Ali**

📧 Passionate Java Backend Developer

🔗 GitHub: https://github.com/arshali-dev

---

## ⭐ Support

If you found this project helpful, please consider **starring ⭐ the repository**.

It motivates me to build and share more projects.

---

> **Built with ❤️ using Spring Boot, Spring Data JPA, PostgreSQL, and Java.**
