# Cross-Application REST API Integration 

## Team

- **Student ID:** `72786`
- **Partner Student ID:** `73500`

## Application Description

This project is an independent online marketplace web application built with **Spring Boot 3 (Java 21)**. It manages its own products in a local **H2** database, exposes a full REST API, and retrieves external supplier products from the partner application's REST API (`73500`) via the backend (`ExternalProductService`). Both local and external products are displayed in the web interface with clear source labels.

To handle Render free-tier spin-downs and H2 in-memory resets, the application uses a `CommandLineRunner` to automatically seed default products (`USB-C Cable` and `Desk Lamp`) on startup if the database is empty.

## Deployed Applications & Links

- **My Deployed Application:** [https://cross-application-rest-api-integration.onrender.com](https://cross-application-rest-api-integration.onrender.com)
- **My GitHub Repository:** [https://github.com/72786-Rudzenia/Cross-Application-REST-API-Integration](https://github.com/72786-Rudzenia/Cross-Application-REST-API-Integration)
- **Partner Deployed Application:** [https://marketplace-main-73500.onrender.com](https://marketplace-main-73500.onrender.com)
- **Partner GitHub Repository:** [https://github.com/vistula-team-project-73500/cross-app-rest-integration](https://github.com/vistula-team-project-73500/cross-app-rest-integration)

## Cross-Integration

- **Partner API consumed by this app (backend):** `[https://marketplace-main-73500.onrender.com/api/products](https://marketplace-main-73500.onrender.com/api/products)`
- **Our API consumed by partner:** `[https://cross-application-rest-api-integration.onrender.com/api/products](https://cross-application-rest-api-integration.onrender.com/api/products)`
- Both applications communicate exclusively via REST APIs with no direct database access.
- If the partner API is temporarily unavailable, fallback handling keeps all local CRUD operations working.

## Architecture

```mermaid
flowchart LR
    U1[User Browser] --> A[My Marketplace App 72786\nSpring Boot 3 / Java 21]
    U2[Partner User Browser] --> B[Partner Marketplace App 73500\nSpring Boot]

    A --> DB1[(H2 Local DB)]
    B --> DB2[(Partner DB)]

    A -->|Backend REST call\nGET /api/products + fallback| B
    B -->|Backend REST call\nGET /api/products| A

    A -->|Local + external products| U1
    B -->|Local + external products| U2
```

## REST API Documentation

**Base URL (production):** `[https://cross-application-rest-api-integration.onrender.com](https://cross-application-rest-api-integration.onrender.com)`  
**Base URL (local):** `http://localhost:8080`

### Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/products` | Get all local products |
| `GET` | `/api/products/{id}` | Get local product by ID |
| `POST` | `/api/products` | Create a new local product |
| `PUT` | `/api/products/{id}` | Update an existing local product |
| `DELETE` | `/api/products/{id}` | Delete a local product |
| `GET` | `/api/external/products` | Get partner products via backend (with fallback) |

## Example Requests & JSON Responses

### 1. `GET /api/products`

```bash
curl -s https://cross-application-rest-api-integration.onrender.com/api/products
```

```json
[
  {
    "id": 1,
    "name": "USB-C Cable",
    "description": "1m braided cable",
    "price": 9.99,
    "category": "Electronics"
  },
  {
    "id": 2,
    "name": "Desk Lamp",
    "description": "Warm LED lamp",
    "price": 29.5,
    "category": "Home"
  }
]
```

### 2. `POST /api/products`

```bash
curl -s -X POST https://cross-application-rest-api-integration.onrender.com/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"USB-C Cable","description":"1m braided cable","price":9.99,"category":"Electronics"}'
```

Response (`201 Created` / `200 OK`):

```json
{
  "id": 1,
  "name": "USB-C Cable",
  "description": "1m braided cable",
  "price": 9.99,
  "category": "Electronics"
}
```

### 3. `DELETE /api/products/{id}`

```bash
curl -s -X DELETE https://cross-application-rest-api-integration.onrender.com/api/products/1
```

### 4. `GET /api/external/products`

```bash
curl -s https://cross-application-rest-api-integration.onrender.com/api/external/products
```

**When partner API is available:**

```json
{
  "source": "partner",
  "available": true,
  "items": [
    {
      "id": 1,
      "name": "Wireless Mouse",
      "description": "Ergonomic wireless mouse with USB receiver",
      "price": 24.99,
      "category": "Electronics"
    },
    {
      "id": 2,
      "name": "Mechanical Keyboard",
      "description": "Compact mechanical keyboard with blue switches",
      "price": 59.9,
      "category": "Electronics"
    }
  ],
  "message": "External products loaded successfully."
}
```

**When partner API is temporarily unavailable:**

```json
{
  "source": "partner",
  "available": false,
  "items": [],
  "message": "External supplier API is temporarily unavailable"
}
```

## Running Locally

### Prerequisites
- **Java 21**
- Maven (or included Maven Wrapper)

### Steps (Windows PowerShell)

```powershell
git clone https://github.com/72786-Rudzenia/Cross-Application-REST-API-Integration.git
cd Cross-Application-REST-API-Integration
$env:PARTNER_API_BASE_URL="https://marketplace-main-73500.onrender.com"
$env:PARTNER_API_PRODUCTS_PATH="/api/products"
.\mvnw.cmd spring-boot:run
```

Open `http://localhost:8080` in your browser.

## Deployment (Render)

A root `Dockerfile` is included for independent deployment on Render.

**Environment variables:**
- `PARTNER_API_BASE_URL` = `[https://marketplace-main-73500.onrender.com](https://marketplace-main-73500.onrender.com)`
- `PARTNER_API_PRODUCTS_PATH` = `/api/products`

## Screenshots

### Local DB API Response (`GET /api/products`)
![Local DB API JSON](doc/1.png)

### Marketplace Web Interface (Local & External Supplier Products)
![Marketplace UI](doc/2.png)
