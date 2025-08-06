# Coffee Shop Management System

A simple Spring Boot application for managing a coffee shop's products, customers, and orders.

## Features

- **Product Management**: Add, update, delete, and search products by category
- **Customer Management**: Manage customer information and profiles
- **Order Management**: Create orders, track status, and manage inventory
- **RESTful APIs**: Complete REST endpoints for all operations
- **In-memory Database**: H2 database for easy development and testing

## Tech Stack

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: H2 (in-memory)
- **ORM**: Spring Data JPA
- **Build Tool**: Maven

## Project Structure

```
src/main/java/com/coffeeshop/
├── CoffeeShopApplication.java          # Main application class
├── entity/
│   ├── Product.java                    # Product entity
│   ├── Customer.java                   # Customer entity
│   ├── Order.java                      # Order entity
│   └── OrderItem.java                  # Order item entity
├── repository/
│   ├── ProductRepository.java          # Product data access
│   ├── CustomerRepository.java         # Customer data access
│   └── OrderRepository.java            # Order data access
├── controller/
│   ├── ProductController.java          # Product REST endpoints
│   ├── CustomerController.java         # Customer REST endpoints
│   └── OrderController.java            # Order REST endpoints
└── config/
    └── DataLoader.java                 # Sample data initialization
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone the repository or create the project structure
2. Navigate to the project directory
3. Run the application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### H2 Console

Access the H2 database console at: `http://localhost:8080/h2-console`

- **JDBC URL**: `jdbc:h2:mem:coffeeshop`
- **Username**: `fia`
- **Password**: (empty)

## API Endpoints

### Products

- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/category/{category}` - Get products by category
- `GET /api/products/search?name={name}` - Search products by name
- `GET /api/products/available` - Get products with stock > 0
- `POST /api/products` - Create new product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Customers

- `GET /api/customers` - Get all customers
- `GET /api/customers/{id}` - Get customer by ID
- `GET /api/customers/email/{email}` - Get customer by email
- `POST /api/customers` - Create new customer
- `PUT /api/customers/{id}` - Update customer
- `DELETE /api/customers/{id}` - Delete customer

### Orders

- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID
- `GET /api/orders/customer/{customerId}` - Get orders by customer
- `GET /api/orders/status/{status}` - Get orders by status
- `POST /api/orders` - Create new order
- `PUT /api/orders/{id}/status` - Update order status

## Sample Data

The application comes with sample data:

### Products
- Espresso ($2.50)
- Cappuccino ($4.00)
- Latte ($4.50)
- Green Tea ($3.00)
- Croissant ($3.50)
- Muffin ($2.75)
- Club Sandwich ($8.50)

### Customers
- John Doe (john.doe@email.com)
- Jane Smith (jane.smith@email.com)
- Bob Johnson (bob.johnson@email.com)

## Example API Calls

### Create a Customer
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"name": "Alice Cooper", "email": "alice@email.com", "phone": "555-0104"}'
```

### Create a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Americano", "description": "Black coffee", "price": 3.00, "stock": 100, "category": "COFFEE"}'
```

### Create an Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "items": [
      {"productId": 1, "quantity": 2},
      {"productId": 5, "quantity": 1}
    ]
  }'
```

### Update Order Status
```bash
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "PREPARING"}'
```

## Next Steps

This is a basic implementation. You can extend it with:

- User authentication and authorization
- Payment processing
- Order notifications
- Reporting and analytics
- Frontend web interface
- Mobile app integration
- Email notifications
- Inventory alerts
- Loyalty program
- Multi-location support