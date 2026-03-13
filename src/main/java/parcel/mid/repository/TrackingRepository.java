package parcel.mid.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import parcel.mid.domain.Tracking;

public interface TrackingRepository extends JpaRepository<Tracking, UUID> {
}
