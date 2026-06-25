# 📘 Learning REST APIs with Spring Boot

This project is a Spring Boot REST API application built to learn and demonstrate core REST principles such as CRUD operations, request validation, proper HTTP status codes, and layered architecture.

The application manages Student data and exposes RESTful endpoints for creating, reading, updating, and deleting records using Spring Boot, Spring Data JPA, and PostgreSQL.

# 🛠 Tech Stack

 - Java 17+

 - Spring Boot

 - Spring Web

 - Spring Data JPA

 - PostgreSQL

 - Hibernate

 - ModelMapper

 - Lombok

 - Maven
# 📂 Project Structure

src/main/java

├── controller        → REST Controllers

├── service           → Service interfaces

├── service/impl      → Business logic implementations

├── repository        → JPA repositories

├── entity            → Database entities

├── dto               → Request & response DTOs

├── config            → Configuration classes

# ✨ Features

 - Create a new student

 - Get all students

 - Get student by ID

 - Update student (PUT)

 - Partial update student (PATCH)

 - Delete student

 - Request validation using @Valid

 - Clean DTO-based API design
# 🌐 API Endpoints

## Base URL:

http://localhost:8080/api/students

Method  -  Endpoint	 -   Description

GET	   -   /students - Get all students

GET    -   /students/{id}  - Get student by ID

POST   -  /students	- Create a new student

PUT	  - /students/{id} - Update student

PATCH  -  /students/{id} - 	Partial update

DELETE	- /students/{id} - Delete student

# 📥 Sample Request Body (POST / PUT)
{
"name": "John Doe",
"email": "john.doe@gmail.com"
}

# 📤 Sample Delete Response
{
"message": "Student deleted successfully"
}

# ⚙️ Database Configuration
 PostgreSQL is used as the database.

## Properties :
spring.datasource.url=jdbc:postgresql://localhost:5432/studentsdb
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# ▶️ How to Run the Project

1. Clone the repository

   - git clone <repository-url>

2. Create a PostgreSQL database

   - CREATE DATABASE studentsdb;

3. Update database credentials in application.properties

4. Run the application

   - mvn spring-boot:run
# 🎯 Learning Objectives

 - Understand REST API design

 - Learn Spring Boot annotations

 - Implement DTO pattern

 - Handle validations and exceptions

 - Use ModelMapper for object mapping

 - Build clean layered architecture

# 👨‍💻 Author

## Satyam Kumar 
### Full Stack Software Engineer
### Bachelor’s in Computer Science
