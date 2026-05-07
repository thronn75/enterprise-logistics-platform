package com.thronn.logistics.shipment.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateShipmentRequest(
    @NotBlank String senderName,
    @NotBlank String senderAddress,
    @NotBlank String receiverName,
    @NotBlank String receiverAddress,
    @NotBlank String packageDescription
)
{
}
