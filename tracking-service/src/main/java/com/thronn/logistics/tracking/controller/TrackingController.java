package com.thronn.logistics.tracking.controller;

import com.thronn.logistics.tracking.dto.TrackingEventResponse;
import com.thronn.logistics.tracking.service.TrackingQueryService;
import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tracking")
public class TrackingController
{
    private final TrackingQueryService trackingQueryService;

    public TrackingController(TrackingQueryService trackingQueryService)
    {
        this.trackingQueryService = trackingQueryService;
    }

    @GetMapping("/{shipmentId}")
    public List<TrackingEventResponse> getTrackingTimeline(@PathVariable("shipmentId") UUID shipmentId)
    {
        return trackingQueryService.getTrackingTimeline(shipmentId);
    }
}
