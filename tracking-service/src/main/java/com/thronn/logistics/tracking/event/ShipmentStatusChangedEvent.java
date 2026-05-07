package com.thronn.logistics.tracking.event;

import java.time.Instant;
import java.util.UUID;

public record ShipmentStatusChangedEvent(
    UUID shipmentId,
    String status,
    Instant changedAt
)
{
}
