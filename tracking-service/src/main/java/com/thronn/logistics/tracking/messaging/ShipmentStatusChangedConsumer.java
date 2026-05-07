package com.thronn.logistics.tracking.messaging;

import com.thronn.logistics.tracking.event.ShipmentStatusChangedEvent;
import com.thronn.logistics.tracking.model.TrackingEvent;
import com.thronn.logistics.tracking.repository.TrackingEventRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ShipmentStatusChangedConsumer
{
    private final TrackingEventRepository trackingEventRepository;

    public ShipmentStatusChangedConsumer(TrackingEventRepository trackingEventRepository)
    {
        this.trackingEventRepository = trackingEventRepository;
    }

    @KafkaListener(
        topics = "shipment-status-changed",
        groupId = "tracking-service",
        containerFactory = "shipmentStatusChangedKafkaListenerContainerFactory"
    )
    public void handleShipmentStatusChanged(ShipmentStatusChangedEvent event)
    {
        TrackingEvent trackingEvent = new TrackingEvent(
            event.shipmentId(),
            event.status(),
            "Shipment status changed to " + event.status() + ".",
            event.changedAt()
        );
        trackingEventRepository.save(trackingEvent);
    }
}
