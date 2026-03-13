package parcel.mid.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import parcel.mid.domain.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, UUID> {
}
