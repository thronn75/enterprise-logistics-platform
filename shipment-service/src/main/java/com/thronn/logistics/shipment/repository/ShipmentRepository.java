package com.thronn.logistics.shipment.repository;

import com.thronn.logistics.shipment.model.Shipment;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentRepository extends JpaRepository<Shipment, UUID>
{
}
