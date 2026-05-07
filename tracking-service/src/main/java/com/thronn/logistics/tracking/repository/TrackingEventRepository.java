package com.thronn.logistics.tracking.repository;

import com.thronn.logistics.tracking.model.TrackingEvent;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrackingEventRepository extends JpaRepository<TrackingEvent, UUID>
{
    List<TrackingEvent> findByShipmentIdOrderByEventTimeAsc(UUID shipmentId);
}
