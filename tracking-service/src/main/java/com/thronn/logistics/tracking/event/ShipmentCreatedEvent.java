package com.thronn.logistics.tracking.event;

import java.time.Instant;
import java.util.UUID;

public record ShipmentCreatedEvent(
    UUID shipmentId,
    String senderName,
    String receiverName,
    Instant createdAt
)
{
}
