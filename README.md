
# Restaurant Management System

A full-stack Restaurant Management System built using Java, Spring Boot, Spring Data JPA, MySQL, React and JavaScript.

The application is designed to manage restaurant operations, including customers, menu items, orders, order items and table reservations.

## Project Structure

```text
resturent-management-system/
│
├── backend/
│   ├── src/main/java/com/restaurant/management/
│   │   ├── controller/
│   │   ├── entity/
│   │   ├── exception/
│   │   ├── repository/
│   │   ├── service/
│   │   └── ResturentManagementSystemApplication.java
│   │
│   ├── src/main/resources/
│   │   └── application.properties
│   │
│   └── pom.xml
│
├── restaurant-frontend/
│   ├── src/
│   │   ├── assets/
│   │   ├── services/
│   │   ├── App.jsx
│   │   ├── App.css
│   │   ├── index.css
│   │   └── main.jsx
│   │
│   ├── package.json
│   └── vite.config.js
│
├── .gitignore
└── README.md
```

## Technologies Used

### Backend
- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- RESTful APIs
- Jakarta Validation

### Frontend
- React 19
- JavaScript
- Axios
- React Router DOM
- Vite

## Backend Features

### 1. Customer Management
- Add new customers
- View all customers
- Get customer by ID
- Update customer details
- Delete customers
- Validate customer information

### 2. Menu Management
- Add menu items
- View all menu items
- Get menu item by ID
- Update menu items
- Delete menu items
- Manage food availability

### 3. Order Management
- Create orders
- View all orders
- Get order by ID
- Update orders
- Delete orders
- Manage order status

### 4. Order Item Management
- Add items to an order
- Associate menu items with orders
- View all order items
- Get order item by ID
- Update order items
- Delete order items
- Calculate item subtotal

### 5. Table Reservation Management
- Create table reservations
- Associate reservations with customers
- View all reservations
- Get reservation by ID
- Update reservations
- Delete reservations
- Validate reservation dates

## REST API Endpoints

Base URL:

```text
http://localhost:8080
```

### Customer APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/customers | Create customer |
| GET | /api/customers | Get all customers |
| GET | /api/customers/{id} | Get customer by ID |
| PUT | /api/customers/{id} | Update customer |
| DELETE | /api/customers/{id} | Delete customer |

### Menu Item APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/menu-items | Create menu item |
| GET | /api/menu-items | Get all menu items |
| GET | /api/menu-items/{id} | Get menu item by ID |
| PUT | /api/menu-items/{id} | Update menu item |
| DELETE | /api/menu-items/{id} | Delete menu item |

### Order APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/orders | Create order |
| GET | /api/orders | Get all orders |
| GET | /api/orders/{id} | Get order by ID |
| PUT | /api/orders/{id} | Update order |
| DELETE | /api/orders/{id} | Delete order |

### Order Item APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/orderitems/orders/{orderId}/menuItems/{menuItemId} | Create order item |
| GET | /api/orderitems | Get all order items |
| GET | /api/orderitems/{id} | Get order item by ID |
| PUT | /api/orderitems/{id}/orders/{orderId}/menuItems/{menuItemId} | Update order item |
| DELETE | /api/orderitems/{id} | Delete order item |

### Table Reservation APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/tablereservations/customer/{customerId} | Create reservation |
| GET | /api/tablereservations | Get all reservations |
| GET | /api/tablereservations/{id} | Get reservation by ID |
| PUT | /api/tablereservations/{id}/customer/{customerId} | Update reservation |
| DELETE | /api/tablereservations/{id} | Delete reservation |

## Database Configuration

This project uses MySQL.

Create the database:

```sql
CREATE DATABASE restaurant_management;
```

Configure database credentials through environment variables in `application.properties`:

```properties
spring.application.name=restaurant-management-system

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/restaurant_management}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

Set the `DB_PASSWORD` environment variable before running the backend.

## How to Run the Backend

### Step 1: Navigate to backend

```bash
cd backend
```

### Step 2: Run the Spring Boot application

Windows:

```bash
mvnw.cmd spring-boot:run
```

Linux / macOS:

```bash
./mvnw spring-boot:run
```

Backend runs at:

```text
http://localhost:8080
```

## How to Run the Frontend

### Step 1: Navigate to frontend

```bash
cd restaurant-frontend
```

### Step 2: Install dependencies

```bash
npm install
```

### Step 3: Start development server

```bash
npm run dev
```

Frontend runs at the Vite development URL, normally:

```text
http://localhost:5173
```

## Current Development Status

- Backend REST API implementation: Completed
- Customer management backend: Completed
- Menu management backend: Completed
- Order management backend: Completed
- Order item backend: Completed
- Table reservation backend: Completed
- React frontend: In progress
- Frontend and backend integration: Pending

## Future Improvements

- Complete restaurant dashboard UI
- Integrate React frontend with Spring Boot APIs
- Add customer and menu management pages
- Add order management dashboard
- Add table reservation interface
- Implement authentication and authorization
- Add automated backend and frontend tests

## Author

Developed as a full-stack development project using Java and React.
