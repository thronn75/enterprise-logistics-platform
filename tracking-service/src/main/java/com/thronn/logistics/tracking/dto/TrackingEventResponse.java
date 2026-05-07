package com.thronn.logistics.tracking.dto;

import java.time.Instant;
import java.util.UUID;

public record TrackingEventResponse(
    UUID id,
    UUID shipmentId,
    String status,
    String description,
    Instant eventTime
)
{
}
