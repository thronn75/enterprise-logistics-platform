package com.thronn.logistics.shipment.controller;

import com.thronn.logistics.shipment.dto.CreateShipmentRequest;
import com.thronn.logistics.shipment.dto.ShipmentResponse;
import com.thronn.logistics.shipment.dto.UpdateShipmentStatusRequest;
import com.thronn.logistics.shipment.service.ShipmentService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController
{
    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService)
    {
        this.shipmentService = shipmentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShipmentResponse createShipment(@Valid @RequestBody CreateShipmentRequest request)
    {
        return shipmentService.createShipment(request);
    }

    @GetMapping
    public List<ShipmentResponse> getAllShipments()
    {
        return shipmentService.getAllShipments();
    }

    @GetMapping("/{id}")
    public ShipmentResponse getShipmentById(@PathVariable("id") UUID id)
    {
        return shipmentService.getShipmentById(id);
    }

    @PatchMapping("/{id}/status")
    public ShipmentResponse updateShipmentStatus(
        @PathVariable("id") UUID id,
        @Valid @RequestBody UpdateShipmentStatusRequest request
    )
    {
        return shipmentService.updateShipmentStatus(id, request);
    }
}
