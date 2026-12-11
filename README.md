# StockPilot

StockPilot is an enterprise inventory and order management project built with Java 21, Spring Boot, Angular and MySQL. This repository is organized as independently deployable services, with local development defaults supplied through Docker Compose.

## Quick start

Requirements: Docker Desktop with Compose, Java 21, Maven 3.9+, Node.js 20+ and npm.

```powershell
docker compose up --build
```

Open the Angular application at `http://localhost:4200`. MySQL data is persisted in a named Docker volume.

## Services

| Component | Port | Database |
| --- | ---: | --- |
| User Service | 8081 | user_db |
| Product Service | 8082 | product_db |
| Inventory Service | 8083 | inventory_db |
| Order Service | 8084 | order_db |
| Angular | 4200 | — |

Each business service owns its schema. Cross-service identifiers are plain IDs; no service reads another service's tables. The gateway, Eureka, and Config Server components from the proposed architecture are still to be added. See `docs/architecture.md`, `docs/api.md`, and `database/`.

## Core workflows

Create products, receive stock, create customer sales orders that reserve available stock, dispatch orders, and review stock movement history. Warehouse and purchase order workflows are not implemented yet.

## Development

Build each backend module from `backend/` with `mvn clean verify`. Run Angular from `frontend/stockpilot-angular` with `npm ci` and `npm start`. Configuration is in `docker-compose.yml`; local overrides may be placed in an untracked `.env` file.

## Project status

This repository is the implementation source. Run the included build and test commands before submission, capture screenshots and test evidence from the running system, and replace the demo credentials. The project does not claim that a GitHub repository, screenshots, or test evidence have been published.
