# BolKart - E-Commerce Application

BolKart is a full-stack Java e-commerce application built with Spring Boot 3, following a multi-module architecture and enterprise-grade coding standards.

## 🚀 Tech Stack
- **Java 17**
- **Spring Boot 3.2.x**
- **Spring Security + JWT**
- **Spring Data JPA + Hibernate**
- **H2 Database** (Default) / MySQL Compatible
- **MapStruct** for DTO Mapping
- **Lombok**
- **OpenAPI / Swagger 3**

## 📂 Project Structure
- `bolkart-common`: Shared DTOs, Enums, Exceptions, Utilities.
- `bolkart-data`: JPA Entities and Repositories.
- `bolkart-service`: Business Logic and Mappers.
- `bolkart-api`: REST Controllers, Security Config, Main Application.

## 🛠 Setup & Run

1. **Clone the repository**
2. **Build the project**
   ```bash
   mvn clean install
   ```
3. **Run the application**
   ```bash
   cd bolkart-api
   mvn spring-boot:run
   ```
   Or run the `BolkartApplication` class from your IDE.

## 📚 API Documentation
Once the application is running, access the Swagger UI at:
http://localhost:8080/swagger-ui/index.html

## 🔑 Default Credentials
You can register a new user via `/api/auth/register`.
To access protected endpoints, use the JWT token returned from `/api/auth/login`.

## 🧪 Testing
Run unit tests using:
```bash
mvn test
```
