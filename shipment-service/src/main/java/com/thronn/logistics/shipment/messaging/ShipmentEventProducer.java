package com.thronn.logistics.shipment.messaging;

import com.thronn.logistics.shipment.event.ShipmentCreatedEvent;
import com.thronn.logistics.shipment.event.ShipmentStatusChangedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ShipmentEventProducer
{
    public static final String SHIPMENT_CREATED_TOPIC = "shipment-created";
    public static final String SHIPMENT_STATUS_CHANGED_TOPIC = "shipment-status-changed";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public ShipmentEventProducer(KafkaTemplate<String, Object> kafkaTemplate)
    {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishShipmentCreated(ShipmentCreatedEvent event)
    {
        kafkaTemplate.send(
            SHIPMENT_CREATED_TOPIC,
            event.shipmentId().toString(),
            event
        );
    }

    public void publishShipmentStatusChanged(ShipmentStatusChangedEvent event)
    {
        kafkaTemplate.send(
            SHIPMENT_STATUS_CHANGED_TOPIC,
            event.shipmentId().toString(),
            event
        );
    }
}
