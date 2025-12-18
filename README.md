# Spring Framework Applications - Vistula University Final Project

This repository contains two Spring Boot applications developed as part of the Java programming course at Vistula University.

**Author:** Sagar  Student id: 61740
**Course:** Java 2 - Spring Framework  
**Deadline:** January 2026

---

## Project Structure

```
├── Task1/          # Spring MVC Application with Thymeleaf
├── Task2/          # REST API with H2 Database
└── README.md
```

---

## Task 1: Spring MVC Application

### Description
A Spring Boot MVC application demonstrating controllers, request mappings, and Thymeleaf templates.

### Technologies Used
- Spring Boot 3.2.1
- Spring Web MVC
- Thymeleaf Template Engine
- Lombok
- Maven

### Project Structure
```
Task1/
├── src/main/java/pl/vistula/task1/
│   ├── Task1Application.java          # Main application class
│   └── controller/
│       └── HelloController.java       # MVC Controller
├── src/main/resources/
│   ├── application.properties
│   ├── templates/
│   │   ├── greeting.html              # Thymeleaf template
│   │   └── welcome.html               # Welcome page template
│   └── static/images/                 # Static resources
└── pom.xml
```

### How to Run
1. Navigate to the Task1 directory:
   ```bash
   cd Task1
   ```
2. Build and run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
   Or in IntelliJ: Right-click `Task1Application.java` → Run

3. Access the application at `http://localhost:8080`

### Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/` | Returns plain text greeting (uses @ResponseBody) |
| GET | `/greeting` | Displays greeting page with Thymeleaf template |
| GET | `/greeting?name=YourName` | Displays personalized greeting |
| GET | `/welcome` | Displays welcome page |

### Screenshots

#### 1. Home Page (http://localhost:8080/)
The root endpoint returns a plain text response using `@ResponseBody` annotation.

#### 2. Greeting Page (http://localhost:8080/greeting?name=Vistula)
The greeting endpoint demonstrates MVC pattern with Thymeleaf template.

#### 3. Welcome Page (http://localhost:8080/welcome)
Additional page showing model attributes usage.

### Key Annotations Explained

- `@Controller` - Marks class as Spring MVC controller
- `@GetMapping` - Maps HTTP GET requests to handler methods
- `@ResponseBody` - Returns data directly as HTTP response body
- `@RequestParam` - Extracts query parameters from URL

---

## Task 2: REST API Application

### Description
A complete REST API for product management using Spring Boot, Spring Data JPA, and H2 in-memory database.

### Technologies Used
- Spring Boot 3.2.1
- Spring Web
- Spring Data JPA
- H2 Database (in-memory)
- Hibernate ORM
- Lombok
- Maven

### Project Structure
```
Task2/
├── src/main/java/pl/vistula/task2/
│   ├── Task2Application.java
│   └── product/
│       ├── api/
│       │   ├── ProductController.java      # REST Controller
│       │   ├── request/
│       │   │   └── ProductRequest.java     # Request DTO
│       │   └── response/
│       │       └── ProductResponse.java    # Response DTO
│       ├── domain/
│       │   └── Product.java                # JPA Entity
│       ├── repository/
│       │   └── ProductRepository.java      # JPA Repository
│       ├── service/
│       │   └── ProductService.java         # Business Logic
│       └── support/
│           ├── ProductExceptionAdvisor.java
│           ├── ProductExceptionSupplier.java
│           └── ProductNotFoundException.java
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

### How to Run
1. Navigate to the Task2 directory:
   ```bash
   cd Task2
   ```
2. Build and run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Access the API at `http://localhost:8080/api/products`
4. Access H2 Console at `http://localhost:8080/console`
   - JDBC URL: `jdbc:h2:mem:testdb`
   - Username: `sa`
   - Password: (leave empty)

### REST API Endpoints

| Method | URL | Description | Request Body |
|--------|-----|-------------|--------------|
| POST | `/api/products` | Create new product | `{"name": "...", "price": ...}` |
| GET | `/api/products` | Get all products | - |
| GET | `/api/products/{id}` | Get product by ID | - |
| PUT | `/api/products/{id}` | Update product | `{"name": "...", "price": ...}` |
| DELETE | `/api/products/{id}` | Delete product | - |

### Testing with Postman

#### 1. CREATE - Add New Product (POST)
```
POST http://localhost:8080/api/products
Content-Type: application/json

{
    "name": "Laptop",
    "price": 2500.00
}
```
**Response (201 Created):**
```json
{
    "id": 1,
    "name": "Laptop",
    "price": 2500.00
}
```

#### 2. READ - Get All Products (GET)
```
GET http://localhost:8080/api/products
```
**Response (200 OK):**
```json
[
    {
        "id": 1,
        "name": "Laptop",
        "price": 2500.00
    }
]
```

#### 3. READ - Get Product by ID (GET)
```
GET http://localhost:8080/api/products/1
```
**Response (200 OK):**
```json
{
    "id": 1,
    "name": "Laptop",
    "price": 2500.00
}
```

#### 4. UPDATE - Modify Product (PUT)
```
PUT http://localhost:8080/api/products/1
Content-Type: application/json

{
    "name": "Gaming Laptop",
    "price": 3500.00
}
```
**Response (200 OK):**
```json
{
    "id": 1,
    "name": "Gaming Laptop",
    "price": 3500.00
}
```

#### 5. DELETE - Remove Product (DELETE)
```
DELETE http://localhost:8080/api/products/1
```
**Response (204 No Content)**

#### 6. Error Handling - Product Not Found
```
GET http://localhost:8080/api/products/999
```
**Response (404 Not Found):**
```
Product with id 999 not found
```

### H2 Database Console

Access the H2 console at `http://localhost:8080/console` to view and query the database directly.

**Connection Settings:**
- JDBC URL: `jdbc:h2:mem:testdb`
- User Name: `sa`
- Password: (empty)

**Sample SQL Queries:**
```sql
-- View all products
SELECT * FROM PRODUCTS;

-- Count products
SELECT COUNT(*) FROM PRODUCTS;
```

### Key Annotations Explained

- `@RestController` - Combines @Controller and @ResponseBody for REST APIs
- `@RequestMapping` - Maps HTTP requests to controller methods
- `@Entity` - Marks class as JPA entity (database table)
- `@Id` - Marks field as primary key
- `@GeneratedValue` - Auto-generates primary key values
- `@Service` - Marks class as service layer component
- `@Repository` - Marks interface as data access component
- `@RestControllerAdvice` - Global exception handling for REST controllers

### Why is ProductRepository empty but still works?

The `ProductRepository` interface extends `JpaRepository<Product, Long>`. Spring Data JPA automatically provides implementations for standard CRUD methods:
- `save()` - Insert or update entity
- `findById()` - Find by primary key
- `findAll()` - Get all entities
- `deleteById()` - Delete by primary key

This is possible because Spring Data JPA creates a proxy implementation at runtime based on the interface definition.

---

## Requirements Checklist

- [x] Two Spring Boot applications (Task1 and Task2)
- [x] Task1: Spring MVC with controller and Thymeleaf views
- [x] Task2: REST API with full CRUD operations
- [x] H2 Database integration with JPA/Hibernate
- [x] Proper project structure with packages
- [x] .gitignore files for both projects
- [x] README.md with documentation
- [x] Testable via browser and Postman

---

## How to Import into IntelliJ IDEA

1. Open IntelliJ IDEA
2. File → Open → Select Task1 or Task2 folder
3. Right-click on `pom.xml` → Maven → Reload Project
4. Wait for dependencies to download
5. Run the main application class

---

## Notes

- Both applications run on port 8080 by default. Run them separately.
- Task2 uses in-memory H2 database - data is lost when application stops.
- Add a `vistula.png` image to `Task1/src/main/resources/static/images/` for the logo.

