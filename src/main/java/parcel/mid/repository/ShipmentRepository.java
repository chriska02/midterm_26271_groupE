package parcel.mid.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import parcel.mid.domain.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, UUID> {
}
