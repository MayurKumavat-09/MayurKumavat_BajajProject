# Local execution guide

1. Install Docker Desktop with Compose. Start Docker Desktop.
2. From the repository root, run `docker compose up --build`.
3. Wait for the `mysql` health check, then open `http://localhost:4200`.
4. The Product Catalog page reads and writes through Product Service. API ports are 8082 (products), 8083 (inventory), and 8084 (orders).
5. Stop with Ctrl+C. To retain records, use `docker compose down`; MySQL data stays in the `mysql-data` volume. To reset local data, run `docker compose down -v`.

For backend development install JDK 21 and Maven 3.9+, then run `mvn -DskipTests package` from the root. For frontend development run `npm install` then `npm start` inside `frontend/stockpilot-angular`.

## Demo data setup

Create a product using the UI. Then receive stock with a POST to `http://localhost:8083/api/v1/inventory/receive`, using the created product ID and `warehouseId: 1`. Create an order with customer ID 1 and warehouse ID 1 at `http://localhost:8084/api/v1/sales-orders`, then dispatch it using `/api/v1/sales-orders/{id}/dispatch`.

The initial backend has no authentication, seeded credentials, warehouse directory, or user interface for inventory and order operations. Use the documented APIs for those workflow demonstrations. The project still needs login and authorization, warehouse and customer CRUD, purchasing, centralized gateway/discovery/configuration, expanded tests, and project-specific submission evidence before it meets the full proposed enterprise scope.
