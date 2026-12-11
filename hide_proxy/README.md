# Hide Proxy

A Spring Boot REST API running on port **8081**, containerised with Docker.

---

## Requirements

- Java 21
- Maven 3.9+
- Docker

---

## Run Locally

```bash
./mvnw spring-boot:run
```

---

## Run with Docker

```bash
# Build the image
docker build -t hide-proxy .

# Run the container
docker run -p 8081:8081 hide-proxy

# Run in background
docker run -d -p 8081:8081 --name hide-proxy hide-proxy
```

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| GET | `/api/products/health` | Health check |

### Example Requests

```bash
curl http://localhost:8081/api/products

curl http://localhost:8081/api/products/1

curl http://localhost:8081/api/products/health
```

### Example Response

```json
{
  "status": "success",
  "count": 4,
  "data": [
    { "id": 1, "name": "Laptop",     "price": 999.99, "category": "Electronics" },
    { "id": 2, "name": "Headphones", "price": 149.99, "category": "Electronics" },
    { "id": 3, "name": "Desk Chair", "price": 299.99, "category": "Furniture"   },
    { "id": 4, "name": "Coffee Mug", "price": 12.99,  "category": "Kitchen"     }
  ]
}
```

---

## Docker Management

```bash
# View logs
docker logs hide-proxy

# Stop the container
docker stop hide-proxy

# Remove the container
docker rm hide-proxy
```
