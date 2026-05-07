package com.thronn.logistics.shipment.dto;

import com.thronn.logistics.shipment.model.ShipmentStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateShipmentStatusRequest(
    @NotNull ShipmentStatus status
)
{
}
