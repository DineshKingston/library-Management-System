# 📚 Library Management System

A simple **Library Management System** built using **Spring Boot**, **Thymeleaf**, and **MySQL**.  
This project is designed for **students** to easily understand CRUD operations and basic web application flow.

---

## 🚀 Features

- Add new books
- View all available books
- Search books by name
- Issue a book
- Return a book
- Delete a book
- Pagination support
- Clean and simple UI using Thymeleaf + CSS

---

## 🛠️ Technologies Used

- Java (JDK 17 / 21)
- Spring Boot
- Spring Data JPA
- Thymeleaf
- MySQL
- HTML, CSS
- Maven

---

## 📂 Project Structure

Library-management-system
│
├── src/main/java
│ └── com.example.library
│ ├── controller
│ ├── model
│ ├── repository
│ └── LibraryApplication.java
│
├── src/main/resources
│ ├── templates
│ │ ├── index.html
│ │ ├── add-book.html
│ │ └── book-list.html
│ ├── static
│ │ └── style.css
│ └── application.properties
│
└── pom.xml


---

## ⚙️ Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE library_db;
CREATE TABLE student(
  int id primary key auto_increment,
  name varchar(50),
  email varchar(50));
```

**application.properties:**
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.thymeleaf.cache=false


How to Run the Project

1. Clone the repository

2. Open the project in VS Code / IntelliJ

3. Make sure MySQL is running

4. Run the application:
      mvn spring-boot:run

5. Open browser:
    http://localhost:8080
