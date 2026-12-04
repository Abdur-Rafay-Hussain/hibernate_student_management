# 🎓 Student Management System

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=28&pause=1000&color=36BCF7&center=true&vCenter=true&width=600&lines=Student+Management+System;Java+%7C+Hibernate+ORM;PostgreSQL+%7C+Maven;Create+%7C+Read+%7C+Update+%7C+Delete" alt="Typing Animation" />

<br/>

**A Java-based Student Management System using Hibernate ORM and PostgreSQL.**

<br/>

![Java](https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk)
![Hibernate](https://img.shields.io/badge/Hibernate-ORM-blue?style=for-the-badge&logo=hibernate)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-316192?style=for-the-badge&logo=postgresql)
![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven)

</div>

---

## 🚀 About The Project

Student Management System is a console-based Java application developed to manage student records efficiently.

It uses Hibernate ORM to interact with a PostgreSQL database without writing SQL queries for every CRUD operation.

The main purpose of this project is to understand Java database connectivity through ORM, entity mapping, sessions, and transactions.

## ✨ Features

- ➕ **Create Student:** Add new student records.
- 🔍 **Read Student:** Search student information using ID.
- ✏️ **Update Student:** Modify existing student information using Hibernate Merge.
- 🗑️ **Delete Student:** Remove student records from the database.

## ⚡ CRUD Operations

<div align="center">

| Operation | Hibernate Method | Description |
|:---:|:---:|---|
| 🟢 CREATE | `persist()` | Insert a new student |
| 🔵 READ | `find()` | Retrieve student data |
| 🟡 UPDATE | `merge()` | Merge updated student data |
| 🔴 DELETE | `remove()` | Delete a student |

</div>

## 🛠️ Tech Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=java,hibernate,postgres,maven" alt="Technology Stack" />

</div>

- Java
- Hibernate ORM 7.4.17.Final
- PostgreSQL
- Maven
- Jakarta Persistence API (JPA)

## 📂 Project Structure

```text
student_management/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── managment/
│       │           ├── App.java
│       │           └── Student.java
│       │
│       └── resources/
│           └── hibernate.cfg.xml
│
├── pom.xml
└── README.md
```

## 🗄️ Database Design

The application manages student records with the following fields:

| Field | Description |
|---|---|
| id | Auto-generated Primary Key |
| name | Student Name |
| email | Unique Email Address |
| age | Student Age |

## ⚙️ Setup & Installation

**1. Clone the repository**

```bash
git clone YOUR_REPOSITORY_URL
```

**2. Navigate to project directory**

```bash
cd student_management
```

**3. Create PostgreSQL database**

```sql
CREATE DATABASE student_db;
```

**4. Configure database connection**

Update your credentials in:

`src/main/resources/hibernate.cfg.xml`

```xml
<property name="hibernate.connection.url">
    jdbc:postgresql://localhost:5433/student_db
</property>

<property name="hibernate.connection.username">
    YOUR_USERNAME
</property>

<property name="hibernate.connection.password">
    YOUR_PASSWORD
</property>
```

**Never upload real database credentials to GitHub.**

**5. Compile the project**

```bash
mvn clean compile
```

**6. Run the application**

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.1:java -Dexec.mainClass="com.managment.App"
```

## 💻 Application Menu

```text
What you want to do?

1. Create Student
2. Read Student Data
3. Update Data
4. Delete Student
```

## 🧠 Hibernate Concepts Practiced

- Entity Mapping using `@Entity`
- Primary Key using `@Id`
- Automatic ID Generation
- Hibernate SessionFactory
- Hibernate Session
- Database Transactions
- `persist()`, `find()`, `merge()` and `remove()`
- Object Relational Mapping (ORM)
- Dirty Checking

## 🎯 Project Objective

The objective of this project is to build a practical understanding of Hibernate ORM and learn how Java applications communicate with relational databases.

## 👨‍💻 Author

**Your Name**

Java Developer | Backend Development Learner

---

<div align="center">

### ⭐ If you like this project, consider giving it a star!

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&size=18&pause=1200&color=36BCF7&center=true&vCenter=true&width=450&lines=Keep+Learning;Keep+Building;Keep+Growing+%F0%9F%9A%80" alt="Footer Animation" />

</div>