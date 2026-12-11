# API reference

Base URL is `http://localhost:<service-port>`. Requests and responses use JSON.

## Product Service (8082)

| Method | Path | Behavior |
|---|---|---|
| GET | `/api/v1/products` | List products |
| GET | `/api/v1/products/{id}` | Get one product |
| POST | `/api/v1/products` | Create product; duplicate SKU returns 409 |
| PUT | `/api/v1/products/{id}` | Update product |
| DELETE | `/api/v1/products/{id}` | Deactivate product |

Product body: `{"sku":"LAP001","name":"Dell Laptop","category":"Computers","unitPrice":65000,"reorderLevel":10}`.

## Inventory Service (8083)

| Method | Path | Behavior |
|---|---|---|
| GET | `/api/v1/inventory` | List product and warehouse balances |
| GET | `/api/v1/inventory/movements` | List stock movements |
| POST | `/api/v1/inventory/receive` | Add received stock |
| POST | `/api/v1/inventory/reserve` | Reserve available stock |
| POST | `/api/v1/inventory/dispatch` | Deduct reserved stock |

Mutation body: `{"productId":1,"warehouseId":1,"quantity":5}`. Insufficient or unreserved stock returns 409.

## Order Service (8084)

| Method | Path | Behavior |
|---|---|---|
| GET | `/api/v1/sales-orders` | List orders |
| GET | `/api/v1/sales-orders/{id}` | Get one order |
| POST | `/api/v1/sales-orders` | Reserve stock and create order |
| POST | `/api/v1/sales-orders/{id}/dispatch` | Dispatch a confirmed order |

Create body: `{"customerId":1,"warehouseId":1,"lines":[{"productId":1,"quantity":2}]}`.

## User Service (8081)

The current service is only an application scaffold. Login, user CRUD and role enforcement have not been implemented yet.
