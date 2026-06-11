# iDream Shoppy

A simple E-Commerce Backend Application built using Spring Boot, Spring Data JPA, MySQL, and Swagger OpenAPI.

## 🚀 Features

- User Management
- Category Management
- Product Management
- Shopping Cart Management
- Order Management
- Image Upload Support
- Global Exception Handling
- DTO Mapping using ModelMapper
- API Documentation using Swagger

## 🛠️ Technologies Used

- Java 17
- Spring Boot 3.3.2
- Spring Data JPA
- MySQL
- Hibernate
- Lombok
- ModelMapper
- Swagger OpenAPI
- Maven

## 📂 Project Structure

```
src/main/java
├── controller
├── dto
├── entity
├── enums
├── exceptions
├── repository
├── request
├── response
├── service
└── config
```

## ⚙️ Setup Instructions

### 1. Clone Repository

```bash
git clone https://github.com/sunny143211/idream-shoppy.git
```

### 2. Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Run Application

```bash
mvn spring-boot:run
```

or

```bash
./mvnw spring-boot:run
```

## 📖 Swagger Documentation

After starting the application:

```
http://localhost:8080/swagger-ui/index.html
```

## 📌 Available Modules

### User APIs

- Create User
- Get User By Id
- Update User
- Delete User

### Category APIs

- Create Category
- Get All Categories
- Update Category
- Delete Category

### Product APIs

- Create Product
- Get Product By Id
- Get All Products
- Update Product
- Delete Product

### Cart APIs

- Add Product To Cart
- Remove Product From Cart
- View Cart

### Order APIs

- Place Order
- View Orders

## 🔄 Future Enhancements

- JWT Authentication
- Spring Security
- Role Based Authorization (Admin/User)
- Microservices Architecture
- API Gateway
- Service Discovery
- Docker Deployment

## 👨‍💻 Author

Sunny Kumar Gajjala

GitHub:
https://github.com/sunny143211
