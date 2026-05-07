package com.thronn.logistics.tracking.service;

import com.thronn.logistics.tracking.dto.TrackingEventResponse;
import com.thronn.logistics.tracking.model.TrackingEvent;
import com.thronn.logistics.tracking.repository.TrackingEventRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class TrackingQueryService
{
    private final TrackingEventRepository trackingEventRepository;

    public TrackingQueryService(TrackingEventRepository trackingEventRepository)
    {
        this.trackingEventRepository = trackingEventRepository;
    }

    public List<TrackingEventResponse> getTrackingTimeline(UUID shipmentId)
    {
        return trackingEventRepository.findByShipmentIdOrderByEventTimeAsc(shipmentId)
            .stream()
            .map(this::mapToResponse)
            .toList();
    }

    private TrackingEventResponse mapToResponse(TrackingEvent event)
    {
        return new TrackingEventResponse(
            event.getId(),
            event.getShipmentId(),
            event.getStatus(),
            event.getDescription(),
            event.getEventTime()
        );
    }
}
