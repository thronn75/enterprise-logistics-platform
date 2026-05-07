# Architecture

## System Overview

Der Client kommuniziert nur mit dem `api-gateway` auf Port `8080`.
Das Gateway routed Requests an interne Services:

- `shipment-service` (`8081`)
- `tracking-service` (`8082`)

`shipment-service` speichert Shipments in PostgreSQL und publiziert Domain Events nach Kafka.
`tracking-service` konsumiert Kafka Events und baut daraus eine Tracking-Timeline in PostgreSQL auf.

## Components

- **API Gateway**: zentraler Entry Point und Request-Routing
- **Shipment Service**: Shipment-CRUD und Event-Produktion
- **Tracking Service**: Event-Konsum und Tracking-Timeline
- **PostgreSQL**: persistente Datenhaltung
- **Kafka**: asynchrone Service-zu-Service-Kommunikation
- **Zookeeper**: Kafka-Koordinator im aktuellen Setup

## Event Flow

1. `POST /api/shipments` im `shipment-service`
2. Shipment wird in PostgreSQL gespeichert
3. `ShipmentCreatedEvent` wird nach Kafka (`shipment-created`) gesendet
4. `tracking-service` konsumiert Event und erstellt initialen `tracking_event`
5. Status-Updates erzeugen `ShipmentStatusChangedEvent` (`shipment-status-changed`)
6. `tracking-service` erweitert die Timeline um neue Status-Einträge
