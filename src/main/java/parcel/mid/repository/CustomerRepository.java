package parcel.mid.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import parcel.mid.domain.Customer;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}
