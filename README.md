# FastFood Backend System

A backend system for a fast food application, built with **Spring Boot** and **Java**, designed to handle menu management, orders, and customer data efficiently.

---

## Features

* Manage menu items and categories
* Handle customer orders with status tracking
* Track inventory and ingredient stock
* Store and manage customer data
* RESTful API endpoints
* Input validation and centralized error handling

---

## Technologies Used

![Java](https://img.shields.io/badge/Java-17-blue?logo=java\&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.0-green?logo=spring\&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-blue?logo=postgresql\&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-red?logo=apachemaven\&logoColor=white)

* Java 17
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Lombok
* Maven
* JUnit & Mockito

---

## Architecture

The system follows a layered architecture:

```
Controller → Service → Repository → Database
```

* **Controller Layer:** Handles API requests
* **Service Layer:** Business logic
* **Repository Layer:** Database interactions
* **Entity Layer:** Maps Java objects to database tables

---

## Getting Started

### Prerequisites

* Java 17+
* Maven 3.8+
* PostgreSQL database

### Setup

1. **Clone the repository**

```bash
git clone https://github.com/your-username/fastfood-backend.git
cd fastfood-backend
```

2. **Configure database** in `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/fastfood
spring.datasource.username=yourusername
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
```

3. **Build and run the application**

```bash
mvn clean install
mvn spring-boot:run
```

4. API is available at:

```
http://localhost:8080/api
```

---

## API Endpoints

**Menu**

* `GET /api/menu` – Get all menu items
* `POST /api/menu` – Add a new menu item
* `PUT /api/menu/{id}` – Update a menu item
* `DELETE /api/menu/{id}` – Delete a menu item

**Orders**

* `GET /api/orders` – List all orders
* `POST /api/orders` – Create a new order
* `PUT /api/orders/{id}/status` – Update order status

**Customers**

* `GET /api/customers` – List all customers
* `POST /api/customers` – Add a new customer

---

## Contributing

1. Fork the repository
2. Create a branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add feature"`
4. Push to branch: `git push origin feature/your-feature`
5. Open a Pull Request

---

## License

MIT License
