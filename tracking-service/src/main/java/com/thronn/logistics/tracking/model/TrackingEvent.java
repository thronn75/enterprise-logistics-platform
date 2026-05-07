package com.thronn.logistics.tracking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tracking_events")
public class TrackingEvent
{
    @Id
    @GeneratedValue
    private UUID id;
    private UUID shipmentId;
    private String status;
    private String description;
    private Instant eventTime;

    protected TrackingEvent()
    {
    }

    public TrackingEvent(UUID shipmentId, String status, String description, Instant eventTime)
    {
        this.shipmentId = shipmentId;
        this.status = status;
        this.description = description;
        this.eventTime = eventTime;
    }

    public UUID getId()
    {
        return id;
    }

    public UUID getShipmentId()
    {
        return shipmentId;
    }

    public String getStatus()
    {
        return status;
    }

    public String getDescription()
    {
        return description;
    }

    public Instant getEventTime()
    {
        return eventTime;
    }
}
