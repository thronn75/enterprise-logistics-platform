package com.thronn.logistics.shipment.event;

import com.thronn.logistics.shipment.model.ShipmentStatus;
import java.time.Instant;
import java.util.UUID;

public record ShipmentStatusChangedEvent(
    UUID shipmentId,
    ShipmentStatus status,
    Instant changedAt
)
{
}
