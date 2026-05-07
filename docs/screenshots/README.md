# Screenshots and Demo Assets

Lege hier alle visuellen Assets fuer den GitHub-Auftritt ab.

## Suggested Files

- `swagger-shipment.png` (Shipment Swagger UI)
- `swagger-tracking.png` (Tracking Swagger UI)
- `docker-containers.png` (laufende Container in Docker Desktop oder `docker ps`)
- `kafka-flow.png` (event flow / logs)
- `terminal-demo.png` (POST -> PATCH -> GET timeline)
- `architecture-diagram.png` (optional export des Mermaid-Diagramms)
- `demo.gif` (20-30 Sekunden End-to-End Flow)

## Recommended GIF Flow

1. Create shipment via Gateway
2. Update shipment status
3. Fetch tracking timeline

Beispiel-Endpunkte:

- `POST http://localhost:8080/api/shipments`
- `PATCH http://localhost:8080/api/shipments/{id}/status`
- `GET http://localhost:8080/api/tracking/{shipmentId}`
