# Coffee Shop API Endpoints

## Product Endpoints

| Operation | Method | Endpoint | Payload | Description |
|-----------|--------|----------|---------|-------------|
| Get all products | GET | `/api/products` | None | Retrieve all products |
| Get product by ID | GET | `/api/products/{id}` | None | Retrieve specific product |
| Get products by category | GET | `/api/products/category/{category}` | None | Get products by category (COFFEE, TEA, PASTRY, SANDWICH, OTHER) |
| Search products | GET | `/api/products/search?name={name}` | None | Search products by name |
| Get available products | GET | `/api/products/available` | None | Get products with stock > 0 |
| Create product | POST | `/api/products` | Product JSON | Create new product |
| Update product | PUT | `/api/products/{id}` | Product JSON | Update existing product |
| Delete product | DELETE | `/api/products/{id}` | None | Delete product |

### Product JSON Payload:
```json
{
  "name": "Espresso",
  "description": "Rich and bold espresso shot",
  "price": 2.50,
  "stock": 100,
  "category": "COFFEE"
}
```

---

## Customer Endpoints

| Operation | Method | Endpoint | Payload | Description |
|-----------|--------|----------|---------|-------------|
| Get all customers | GET | `/api/customers` | None | Retrieve all customers |
| Get customer by ID | GET | `/api/customers/{id}` | None | Retrieve specific customer |
| Get customer by email | GET | `/api/customers/email/{email}` | None | Find customer by email |
| Create customer | POST | `/api/customers` | Customer JSON | Create new customer |
| Update customer | PUT | `/api/customers/{id}` | Customer JSON | Update existing customer |
| Delete customer | DELETE | `/api/customers/{id}` | None | Delete customer |

### Customer JSON Payload:
```json
{
  "name": "John Doe",
  "email": "john.doe@email.com",
  "phone": "555-0101"
}
```

---

## Order Endpoints

| Operation | Method | Endpoint | Payload | Description |
|-----------|--------|----------|---------|-------------|
| Get all orders | GET | `/api/orders` | None | Retrieve all orders |
| Get order by ID | GET | `/api/orders/{id}` | None | Retrieve specific order |
| Get orders by customer | GET | `/api/orders/customer/{customerId}` | None | Get all orders for a customer |
| Get orders by status | GET | `/api/orders/status/{status}` | None | Get orders by status (PENDING, PREPARING, READY, COMPLETED, CANCELLED) |
| Create order | POST | `/api/orders` | Order Request JSON | Create new order |
| Update order status | PUT | `/api/orders/{id}/status` | Status JSON | Update order status |

### Create Order JSON Payload:
```json
{
  "customerId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2
    },
    {
      "productId": 5,
      "quantity": 1
    }
  ]
}
```

### Update Order Status JSON Payload:
```json
{
  "status": "PREPARING"
}
```

---

## Sample cURL Commands

### Create a Customer
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Cooper",
    "email": "alice@email.com",
    "phone": "555-0104"
  }'
```

### Create a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Americano",
    "description": "Black coffee",
    "price": 3.00,
    "stock": 100,
    "category": "COFFEE"
  }'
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

### Get Products by Category
```bash
curl http://localhost:8080/api/products/category/COFFEE
```

### Search Products
```bash
curl "http://localhost:8080/api/products/search?name=espresso"
```

### Update Order Status
```bash
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "PREPARING"}'
```

### Get Customer Orders
```bash
curl http://localhost:8080/api/orders/customer/1
```

---

## Available Categories
- `COFFEE`
- `TEA` 
- `PASTRY`
- `SANDWICH`
- `OTHER`

## Available Order Statuses
- `PENDING`
- `PREPARING`
- `READY`
- `COMPLETED`
- `CANCELLED`

---

## Base URL
All endpoints assume the application is running on `http://localhost:1234`