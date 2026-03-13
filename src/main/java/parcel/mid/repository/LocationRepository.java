package parcel.mid.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import parcel.mid.domain.Location;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LocationRepository extends JpaRepository<Location, UUID> {
    Page<Location> findAll(Pageable pageable);
    boolean existsByCode(String code);
    Location findByVillage(String village);
}
