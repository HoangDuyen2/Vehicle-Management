package tipone.buone.api.vehiclemanagement.repositories;

import org.checkerframework.checker.units.qual.C;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tipone.buone.api.vehiclemanagement.models.entities.Customer;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {
    Optional<Customer> findByTaxNumber(String taxNumber);
    Optional<Customer> findByFullName(String fullName);
    Optional<Customer> findByPhone(String phone);
    Optional<Customer> findByEmail(String email);
}