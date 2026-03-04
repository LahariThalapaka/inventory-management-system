# Spring Boot Inventory Management System

This project is a RESTful Inventory Management System developed using Spring Boot. 
It allows users to manage product details such as adding, updating, deleting, and viewing products stored in the database.

## Features
- Add Product
- Update Product
- Delete Product
- View Products
- REST API using Spring Boot
- MySQL Database Integration

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- REST API

## Project Structure
controller – Handles HTTP requests  
service – Business logic layer  
repository – Database interaction using JPA  
model – Entity classes

## API Endpoints

| Method | Endpoint | Description |
|------|------|------|
| GET | /products | Get all products |
| GET | /products/{id} | Get product by ID |
| POST | /products | Add new product |
| PUT | /products/{id} | Update product |
| DELETE | /products/{id} | Delete product |

## How to Run the Project
1. Clone the repository
2. Open the project in IntelliJ / Eclipse
3. Configure MySQL database in application.properties
4. Run the Spring Boot application

## Author
Lahari Thalapaka
