package com.thronn.logistics.shipment.service;

import com.thronn.logistics.shipment.dto.CreateShipmentRequest;
import com.thronn.logistics.shipment.dto.ShipmentResponse;
import com.thronn.logistics.shipment.dto.UpdateShipmentStatusRequest;
import com.thronn.logistics.shipment.event.ShipmentCreatedEvent;
import com.thronn.logistics.shipment.event.ShipmentStatusChangedEvent;
import com.thronn.logistics.shipment.exception.ShipmentNotFoundException;
import com.thronn.logistics.shipment.messaging.ShipmentEventProducer;
import com.thronn.logistics.shipment.model.Shipment;
import com.thronn.logistics.shipment.model.ShipmentStatus;
import com.thronn.logistics.shipment.repository.ShipmentRepository;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ShipmentService
{
    private final ShipmentRepository shipmentRepository;
    private final ShipmentEventProducer shipmentEventProducer;

    public ShipmentService(
        ShipmentRepository shipmentRepository,
        ShipmentEventProducer shipmentEventProducer
    )
    {
        this.shipmentRepository = shipmentRepository;
        this.shipmentEventProducer = shipmentEventProducer;
    }

    public ShipmentResponse createShipment(CreateShipmentRequest request)
    {
        Shipment shipment = new Shipment();
        shipment.setSenderName(request.senderName());
        shipment.setSenderAddress(request.senderAddress());
        shipment.setReceiverName(request.receiverName());
        shipment.setReceiverAddress(request.receiverAddress());
        shipment.setPackageDescription(request.packageDescription());
        shipment.setStatus(ShipmentStatus.CREATED);
        shipment.setCreatedAt(Instant.now());

        Shipment savedShipment = shipmentRepository.save(shipment);
        shipmentEventProducer.publishShipmentCreated(
            new ShipmentCreatedEvent(
                savedShipment.getId(),
                savedShipment.getSenderName(),
                savedShipment.getReceiverName(),
                savedShipment.getCreatedAt()
            )
        );

        return new ShipmentResponse(
            savedShipment.getId(),
            savedShipment.getSenderName(),
            savedShipment.getReceiverName(),
            savedShipment.getStatus(),
            savedShipment.getCreatedAt()
        );
    }

    public List<ShipmentResponse> getAllShipments()
    {
        return shipmentRepository.findAll()
            .stream()
            .map(this::mapToResponse)
            .toList();
    }

    public ShipmentResponse getShipmentById(UUID id)
    {
        Shipment shipment = shipmentRepository.findById(id)
            .orElseThrow(() -> new ShipmentNotFoundException("Shipment not found with id: " + id));
        return mapToResponse(shipment);
    }

    public ShipmentResponse updateShipmentStatus(UUID id, UpdateShipmentStatusRequest request)
    {
        Shipment shipment = shipmentRepository.findById(id)
            .orElseThrow(() -> new ShipmentNotFoundException("Shipment not found with id: " + id));

        shipment.setStatus(request.status());
        Shipment updatedShipment = shipmentRepository.save(shipment);

        shipmentEventProducer.publishShipmentStatusChanged(
            new ShipmentStatusChangedEvent(
                updatedShipment.getId(),
                updatedShipment.getStatus(),
                Instant.now()
            )
        );

        return mapToResponse(updatedShipment);
    }

    private ShipmentResponse mapToResponse(Shipment shipment)
    {
        return new ShipmentResponse(
            shipment.getId(),
            shipment.getSenderName(),
            shipment.getReceiverName(),
            shipment.getStatus(),
            shipment.getCreatedAt()
        );
    }
}
