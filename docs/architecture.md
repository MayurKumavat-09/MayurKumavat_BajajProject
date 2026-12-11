# Architecture

```mermaid
flowchart LR
  UI[Angular 21 UI :4200] -->|REST| P[Product Service :8082]
  UI -->|REST| I[Inventory Service :8083]
  UI -->|REST| O[Order Service :8084]
  UI -->|REST| U[User Service :8081]
  O -->|reserve / dispatch| I
  P --> PD[(product_db)]
  I --> ID[(inventory_db)]
  O --> OD[(order_db)]
  U --> UD[(user_db)]
```

Each business service owns its schema and stores other service identifiers as scalar IDs. The order service calls inventory over REST before confirming or dispatching a sale. Inventory mutations are transactional within its own database and append movement records.

The provided local composition currently runs four business service containers, MySQL, and Angular. A gateway, Eureka registry, and centralized configuration server are extension points from the proposed design; they are not implemented in this starter. Authentication is also not yet connected to the UI, so this local demo must not be deployed as a production system.
