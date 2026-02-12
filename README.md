# 📁 Spring Boot File Service (AWS S3 + MySQL)

A Spring Boot RESTful application that provides file upload and download functionality using **Amazon S3** for cloud storage and **MySQL** for storing file metadata.  
The project follows clean architecture principles and is suitable for academic and production use.

---

## 🚀 Features

- Upload files to AWS S3
- Download files from AWS S3
- Store file metadata in MySQL
- RESTful APIs using Spring Boot
- Clean layered architecture (Controller, Service, Repository)
- Global exception handling with `@ControllerAdvice`
- Easily extensible to cloud or local storage
- Production-ready structure

---

## 🛠️ Technologies Used

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- MySQL
- AWS S3 (AWS SDK v2)
- Maven

---

## 🧱 Project Architecture

com.file_service.file_service
│
├── controller
├── service
├── repository
├── entity
├── exception
└── FileServiceApplication.java


---

## ⚙️ Configuration

### 1️⃣ Database (MySQL)

Create database:
```sql
CREATE DATABASE file_db;

spring.datasource.url=jdbc:mysql://localhost:3306/file_db
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

AWS S3 Configuration
aws.s3.bucket-name=your-bucket-name
aws.s3.region=us-east-1
aws.access-key=YOUR_ACCESS_KEY
aws.secret-key=YOUR_SECRET_KEY

mvn clean install
mvn spring-boot:run



