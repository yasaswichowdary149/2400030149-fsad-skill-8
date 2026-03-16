# Product Search Module

This is a Spring Boot sample application demonstrating a simple product search feature using Spring Data JPA.

## Features

- Search products by **category**
- Filter products by **price range**
- Sort products by **price**
- Query products **above a price threshold**

## Running the application

1. Run the app using Maven:
   ```bash
   mvn spring-boot:run
   ```

2. Access the endpoints (default port 8080):
   - `GET /products/category/{category}`
   - `GET /products/filter?min={min}&max={max}`
   - `GET /products/sorted`
   - `GET /products/expensive/{price}`

3. Optional: H2 console (in-memory database)
   - Open: `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:productdb`
   - User: `sa`, no password

## Sample data

The application loads sample products at startup via `DataLoader`.
