package parcel.mid.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import parcel.mid.domain.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
}
