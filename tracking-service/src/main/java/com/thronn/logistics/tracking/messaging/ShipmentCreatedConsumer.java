package com.thronn.logistics.tracking.messaging;

import com.thronn.logistics.tracking.event.ShipmentCreatedEvent;
import com.thronn.logistics.tracking.model.TrackingEvent;
import com.thronn.logistics.tracking.repository.TrackingEventRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ShipmentCreatedConsumer
{
    private final TrackingEventRepository trackingEventRepository;

    public ShipmentCreatedConsumer(TrackingEventRepository trackingEventRepository)
    {
        this.trackingEventRepository = trackingEventRepository;
    }

    @KafkaListener(
        topics = "shipment-created",
        groupId = "tracking-service",
        containerFactory = "shipmentCreatedKafkaListenerContainerFactory"
    )
    public void handleShipmentCreated(ShipmentCreatedEvent event)
    {
        TrackingEvent trackingEvent = new TrackingEvent(
            event.shipmentId(),
            "CREATED",
            "Shipment was created and tracking has been initialized.",
            event.createdAt()
        );
        trackingEventRepository.save(trackingEvent);
    }
}
