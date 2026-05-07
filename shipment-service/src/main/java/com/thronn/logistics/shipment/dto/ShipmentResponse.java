package com.thronn.logistics.shipment.dto;

import com.thronn.logistics.shipment.model.ShipmentStatus;
import java.time.Instant;
import java.util.UUID;

public record ShipmentResponse(
    UUID id,
    String senderName,
    String receiverName,
    ShipmentStatus status,
    Instant createdAt
)
{
}
