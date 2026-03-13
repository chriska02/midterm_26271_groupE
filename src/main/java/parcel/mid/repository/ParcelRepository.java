package parcel.mid.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import parcel.mid.domain.Parcel;

public interface ParcelRepository extends JpaRepository<Parcel, UUID> {
}
