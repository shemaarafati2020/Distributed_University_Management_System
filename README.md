# 🎓 Distributed University Management System

A full-stack **Spring Boot MVC** web application for managing university operations including departments, students, lecturers, and courses. Built with a clean layered architecture (Controller → Service → Repository) using **Thymeleaf** for server-side rendering and **MySQL** for persistent storage.

---

## 📋 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Database Schema](#-database-schema)
- [Prerequisites](#-prerequisites)
- [Installation & Setup](#-installation--setup)
- [Running the Application](#-running-the-application)
- [Application Endpoints](#-application-endpoints)
- [Screenshots](#-screenshots)
- [Contributing](#-contributing)
- [License](#-license)

---

## ✨ Features

### CRUD Operations
| Module | Create | Read | Update | Delete |
|---|:---:|:---:|:---:|:---:|
| **Department Management** | ✅ | ✅ | ✅ | ✅ |
| **Student Management** | ✅ | ✅ | ✅ | ✅ |
| **Lecturer Management** | ✅ | ✅ | ✅ | ✅ |
| **Course Management** | ✅ | ✅ | ✅ | ✅ |

### Additional Features
- 📊 **Dashboard** — Home page with real-time entity counts
- 🔗 **Student Enrollment** — Enroll/remove students from courses (Many-to-Many)
- ✅ **Form Validation** — Server-side validation with user-friendly error messages
- 📱 **Responsive UI** — Bootstrap 5 responsive design for all screen sizes
- 🔔 **Flash Messages** — Success/error notifications on CRUD operations
- ⚠️ **Delete Confirmation** — JavaScript confirmation dialogs before deletion

---

## 🛠 Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 17 |
| **Framework** | Spring Boot 3.2.3 |
| **View Engine** | Thymeleaf |
| **ORM** | Spring Data JPA / Hibernate |
| **Database** | MySQL 8.0 |
| **Validation** | Jakarta Bean Validation |
| **Frontend** | Bootstrap 5.3, Bootstrap Icons |
| **Build Tool** | Apache Maven |
| **Dev Tools** | Spring Boot DevTools (live reload) |

---

## 🏗 Architecture

The application follows the **MVC (Model-View-Controller)** architecture with a clear separation of concerns across three layers:

```
┌─────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                    │
│              (Thymeleaf Templates + Bootstrap)           │
└──────────────────────────┬──────────────────────────────┘
                           │  HTTP Request/Response
┌──────────────────────────▼──────────────────────────────┐
│                    CONTROLLER LAYER                      │
│   HomeController · DepartmentController · StudentController   │
│          LecturerController · CourseController           │
└──────────────────────────┬──────────────────────────────┘
                           │  Method Calls
┌──────────────────────────▼──────────────────────────────┐
│                     SERVICE LAYER                        │
│  DepartmentService · StudentService · LecturerService   │
│                    CourseService                         │
└──────────────────────────┬──────────────────────────────┘
                           │  JPA Queries
┌──────────────────────────▼──────────────────────────────┐
│                  REPOSITORY (DAO) LAYER                  │
│  DepartmentRepository · StudentRepository               │
│  LecturerRepository   · CourseRepository                │
└──────────────────────────┬──────────────────────────────┘
                           │  JDBC
┌──────────────────────────▼──────────────────────────────┐
│                    MySQL DATABASE                        │
│                    (university_db)                       │
└─────────────────────────────────────────────────────────┘
```

---

## 📁 Project Structure

```
DistributedUniversitySystem/
├── pom.xml                                    # Maven build configuration
├── README.md
├── src/
│   ├── main/
│   │   ├── java/University/com/
│   │   │   ├── App.java                       # Spring Boot entry point
│   │   │   ├── model/                         # JPA Entity classes
│   │   │   │   ├── Department.java
│   │   │   │   ├── Student.java
│   │   │   │   ├── Lecturer.java
│   │   │   │   └── Course.java
│   │   │   ├── repository/                    # Spring Data JPA repositories
│   │   │   │   ├── DepartmentRepository.java
│   │   │   │   ├── StudentRepository.java
│   │   │   │   ├── LecturerRepository.java
│   │   │   │   └── CourseRepository.java
│   │   │   ├── service/                       # Business logic layer
│   │   │   │   ├── DepartmentService.java
│   │   │   │   ├── StudentService.java
│   │   │   │   ├── LecturerService.java
│   │   │   │   └── CourseService.java
│   │   │   └── controller/                    # MVC controllers
│   │   │       ├── HomeController.java
│   │   │       ├── DepartmentController.java
│   │   │       ├── StudentController.java
│   │   │       ├── LecturerController.java
│   │   │       └── CourseController.java
│   │   └── resources/
│   │       ├── application.properties         # App & DB configuration
│   │       ├── schema.sql                     # Database schema script
│   │       └── templates/                     # Thymeleaf HTML templates
│   │           ├── index.html                 # Dashboard home page
│   │           ├── fragments/
│   │           │   └── layout.html            # Shared navbar, head, footer
│   │           ├── departments/
│   │           │   ├── list.html              # Department listing table
│   │           │   └── form.html              # Create/Edit department form
│   │           ├── students/
│   │           │   ├── list.html
│   │           │   └── form.html
│   │           ├── lecturers/
│   │           │   ├── list.html
│   │           │   └── form.html
│   │           └── courses/
│   │               ├── list.html
│   │               └── form.html
│   └── test/
│       └── java/University/com/
│           └── AppTest.java                   # Unit tests
```

---

## 🗄 Database Schema

### Entity-Relationship Diagram

```
┌──────────────┐       1:N       ┌──────────────┐
│  DEPARTMENTS │────────────────▶│   STUDENTS   │
│──────────────│                 │──────────────│
│ id (PK)      │                 │ id (PK)      │
│ name         │    1:N          │ first_name   │
│ code (UQ)    │────────┐       │ last_name    │
│ description  │        │       │ email (UQ)   │
└──────┬───────┘        │       │ date_of_birth│
       │                │       │ reg_number(UQ)│
       │ 1:N            │       │ dept_id (FK) │
       │                │       └──────┬───────┘
┌──────▼───────┐        │              │
│   COURSES    │        │              │ N:M
│──────────────│        │              │
│ id (PK)      │◀───────┘       ┌──────▼───────┐
│ name         │                │COURSE_STUDENTS│
│ code (UQ)    │◀──────────────▶│──────────────│
│ credits      │                │ course_id(FK)│
│ description  │                │ student_id(FK)│
│ dept_id (FK) │                └──────────────┘
│ lect_id (FK) │
└──────▲───────┘
       │ 1:N
┌──────┴───────┐
│  LECTURERS   │
│──────────────│
│ id (PK)      │
│ first_name   │
│ last_name    │
│ email (UQ)   │
│ employee_no(UQ)│
│ specialization│
│ dept_id (FK) │
└──────────────┘
```

### Table Details

| Table | Description | Key Columns |
|---|---|---|
| `departments` | University departments | `id`, `name`, `code` (unique), `description` |
| `students` | Enrolled students | `id`, `first_name`, `last_name`, `email` (unique), `date_of_birth`, `registration_number` (unique), `department_id` (FK) |
| `lecturers` | Teaching staff | `id`, `first_name`, `last_name`, `email` (unique), `employee_number` (unique), `specialization`, `department_id` (FK) |
| `courses` | Available courses | `id`, `name`, `code` (unique), `credits`, `description`, `department_id` (FK), `lecturer_id` (FK) |
| `course_students` | Enrollment join table | `course_id` (FK), `student_id` (FK) — composite PK |

### Relationships

| Relationship | Type | Description |
|---|---|---|
| Department → Students | One-to-Many | A department has many students |
| Department → Lecturers | One-to-Many | A department has many lecturers |
| Department → Courses | One-to-Many | A department offers many courses |
| Lecturer → Courses | One-to-Many | A lecturer teaches many courses |
| Course ↔ Students | Many-to-Many | A course has many students; a student enrolls in many courses |

---

## 📦 Prerequisites

Before running the application, ensure you have the following installed:

| Requirement | Version | Check Command |
|---|---|---|
| **Java JDK** | 17 or higher | `java -version` |
| **Apache Maven** | 3.8+ | `mvn -version` |
| **MySQL Server** | 8.0+ | `mysql --version` |

---

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/shemaarafati2020/Distributed_University_Management_System.git
cd Distributed_University_Management_System
```

### 2. Create the MySQL Database

```bash
# Log into MySQL
mysql -u root -p

# Run inside MySQL prompt:
CREATE DATABASE IF NOT EXISTS university_db;
```

### 3. Create the Tables

```bash
mysql -u root -p < src/main/resources/schema.sql
```

> **Note:** Alternatively, tables are auto-created by Hibernate (`ddl-auto=update`) on first application startup.

### 4. Configure Database Credentials

Edit `src/main/resources/application.properties` if your MySQL credentials differ from the defaults:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/university_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=root
```

### 5. Build the Project

```bash
mvn clean package -DskipTests
```

---

## ▶️ Running the Application

### Option 1: Using Maven

```bash
mvn spring-boot:run
```

### Option 2: Using the JAR file

```bash
java -jar target/DistributedUniversitySystem-1.0-SNAPSHOT.jar
```

Once started, open your browser and navigate to:

```
http://localhost:8080
```

---

## 🌐 Application Endpoints

### Web Pages

| URL | Method | Description |
|---|---|---|
| `/` | GET | Dashboard with entity counts |
| `/departments` | GET | List all departments |
| `/departments/new` | GET | Add new department form |
| `/departments/save` | POST | Save a department |
| `/departments/edit/{id}` | GET | Edit department form |
| `/departments/delete/{id}` | GET | Delete a department |
| `/students` | GET | List all students |
| `/students/new` | GET | Add new student form |
| `/students/save` | POST | Save a student |
| `/students/edit/{id}` | GET | Edit student form |
| `/students/delete/{id}` | GET | Delete a student |
| `/lecturers` | GET | List all lecturers |
| `/lecturers/new` | GET | Add new lecturer form |
| `/lecturers/save` | POST | Save a lecturer |
| `/lecturers/edit/{id}` | GET | Edit lecturer form |
| `/lecturers/delete/{id}` | GET | Delete a lecturer |
| `/courses` | GET | List all courses |
| `/courses/new` | GET | Add new course form |
| `/courses/save` | POST | Save a course |
| `/courses/edit/{id}` | GET | Edit course form |
| `/courses/delete/{id}` | GET | Delete a course |
| `/courses/{id}/enroll/{studentId}` | POST | Enroll student in course |
| `/courses/{id}/remove/{studentId}` | GET | Remove student from course |

---

## 📸 Screenshots

> After running the app, access the following pages in your browser:

| Page | URL |
|---|---|
| 🏠 Dashboard | `http://localhost:8080/` |
| 🏢 Departments List | `http://localhost:8080/departments` |
| 👨‍🎓 Students List | `http://localhost:8080/students` |
| 👩‍🏫 Lecturers List | `http://localhost:8080/lecturers` |
| 📚 Courses List | `http://localhost:8080/courses` |

---

## 🤝 Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add your feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).

---

## 👤 Author

**Shema Arafati**
- GitHub: [@shemaarafati2020](https://github.com/shemaarafati2020)
