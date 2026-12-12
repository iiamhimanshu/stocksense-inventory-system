# stocksense-inventory-system
A full stack inventory management application built with Java Spring Boot and React. Track products, categories, suppliers and stock levels through a secure REST API.

**Status** -> Under active development (Phase 5 in progress: categories and suppliers ✅, pagination next

## Tech Stack
- **Backend:** Java 17, Spring Boot, Spring Data JPA, Spring Security
- **Database:** MySQL
- **Frontend:** React
- **Tools:** Git, GitHub, Maven, Postman

## Planned Features

- [x] Product CRUD APIs
- [x] MySQL persistence with Spring Data JPA
- [x] Layered architecture (controller, service, repository)
- [x] DTOs and request validation
- [x] Global exception handling with consistent JSON errors
- [x] Duplicate product name protection (`409 Conflict`)
- [x] Categories (many-to-one relationship)
- [x] Suppliers (many-to-many relationship)
- [x] N+1 query prevention (entity graphs and batch fetching)
- [ ] Pagination and sorting
- [ ] JWT authentication with roles (Admin / Staff)
- [ ] React dashboard
- [ ] Stock history and low-stock alerts
- [ ] Docker and deployment


## API Endpoints

### Products

| Method | URL | Description | Success |
|---|---|---|---|
| GET | `/api/products` | List all products | 200 |
| GET | `/api/products/{id}` | Get one product | 200 |
| GET | `/api/products/low-stock` | Products with quantity below 10 | 200 |
| GET | `/api/products/search?name=` | Search by name (case-insensitive) | 200 |
| POST | `/api/products` | Create a product | 201 |
| PUT | `/api/products/{id}` | Update a product | 200 |
| DELETE | `/api/products/{id}` | Delete a product | 204 |

### Categories

| Method | URL | Description | Success |
|---|---|---|---|
| GET | `/api/categories` | List all categories | 200 |
| GET | `/api/categories/{id}` | Get one category | 200 |
| GET | `/api/categories/{id}/products` | Products in a category | 200 |
| POST | `/api/categories` | Create a category | 201 |
| PUT | `/api/categories/{id}` | Update a category | 200 |
| DELETE | `/api/categories/{id}` | Delete a category (only if no products use it) | 204 |

### Suppliers

| Method | URL | Description | Success |
|---|---|---|---|
| GET | `/api/suppliers` | List all suppliers | 200 |
| GET | `/api/suppliers/{id}` | Get one supplier | 200 |
| GET | `/api/suppliers/{id}/products` | Products supplied by a supplier | 200 |
| POST | `/api/suppliers` | Create a supplier | 201 |
| PUT | `/api/suppliers/{id}` | Update a supplier | 200 |
| DELETE | `/api/suppliers/{id}` | Delete a supplier (only if no products use it) | 204 |


### Example request

`POST /api/products`

```json
{
  "name": "Mechanical Keyboard",
  "price": 1999.00,
  "quantity": 30,
  "categoryId": 1,
  "supplierIds": [1, 2]
}
```

### Example response (`201 Created`)

```json
{
  "id": 1,
  "name": "Mechanical Keyboard",
  "price": 1999.00,
  "quantity": 30,
  "categoryId": 1,
  "categoryName": "Electronics",
  "suppliers": [
    { "id": 2, "name": "GadgetCo" },
    { "id": 1, "name": "TechCorp" }
  ]
}
```

The `Location` header points to the new resource (`/api/products/1`).

## Validation Rules

### Product

| Field | Rules |
|---|---|
| `name` | Required, not blank, max 100 characters, unique (case-insensitive) |
| `price` | Required, greater than 0, up to 8 digits and 2 decimals |
| `quantity` | Required, 0 or more |
| `categoryId` | Required, must reference an existing category |
| `supplierIds` | Optional set of ids, every id must reference an existing supplier |

### Category

| Field | Rules |
|---|---|
| `name` | Required, not blank, max 50 characters, unique (case-insensitive) |
| `description` | Optional, max 255 characters |

### Supplier

| Field | Rules |
|---|---|
| `name` | Required, not blank, max 100 characters, unique (case-insensitive) |
| `email` | Required, valid email format, max 100 characters |
| `phone` | Optional, 7 to 20 digits or symbols (`+`, `-`, parentheses) |


| Status | When |
|---|---|
| `400 Bad Request` | Validation fails, malformed JSON, or an invalid parameter type |
| `404 Not Found` | A product, category or supplier id does not exist (including ids referenced in a request body) |
| `409 Conflict` | Duplicate name, or deleting a category or supplier that products still use |
| `500 Internal Server Error` | Unexpected server error (details are logged, never returned) |

## Design Notes

- **DTOs everywhere:** entities are never exposed through the API.
- **Lazy loading with explicit fetching:** relationships are lazy by default. Many-to-one data is joined with `@EntityGraph`, and collections use Hibernate batch fetching, which avoids N+1 queries.
- **Open-in-view disabled:** all database access happens inside the service layer's transactions.
- **Business rules in the service layer,** with database constraints as the final safeguard (for example unique names).



## How to Run

Setup instructions will be added as the project develops.


## Author
Himanshu Tiwari
****
[GitHub](https://github.com/iiamhimanshu) | [LinkedIn](https://www.linkedin.com/in/himanshut1/)
