package parcel.mid.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import parcel.mid.domain.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, UUID> {
}
