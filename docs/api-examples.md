# API Examples

## Create Shipment

```bash
curl -X POST http://localhost:8080/api/shipments \
  -H "Content-Type: application/json" \
  -d '{
    "senderName": "ACME GmbH",
    "senderAddress": "Berlin",
    "receiverName": "TechStore",
    "receiverAddress": "Kosice",
    "packageDescription": "Demo package"
  }'
```

## Get All Shipments

```bash
curl http://localhost:8080/api/shipments
```

## Update Shipment Status

```bash
curl -X PATCH http://localhost:8080/api/shipments/<SHIPMENT_ID>/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "IN_TRANSIT"
  }'
```

## Get Tracking Timeline

```bash
curl http://localhost:8080/api/tracking/<SHIPMENT_ID>
```

## Service Swagger UIs

- `http://localhost:8081/swagger-ui.html`
- `http://localhost:8082/swagger-ui.html`
