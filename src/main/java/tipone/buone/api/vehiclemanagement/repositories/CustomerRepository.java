package tipone.buone.api.vehiclemanagement.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tipone.buone.api.vehiclemanagement.models.dto.CustomerProjection;
import tipone.buone.api.vehiclemanagement.models.entities.Customer;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, String>, JpaSpecificationExecutor<Customer> {
    Optional<Customer> findByPhone(String phone);
    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByIdAndIsActiveTrue(String id);
    @Query("SELECT c FROM customers c JOIN FETCH c.country WHERE c.id = :id AND c.isActive = true")
    Optional<Customer> findByIdWithCountryAndIsActiveTrue(@Param("id") String id);
    @Query("SELECT c.id AS id, c.fullName AS fullName, c.email AS email, c.phone AS phone, " +
            "c.taxNumber AS taxNumber, c.address AS address, c.country.dial AS dial, c.country.code AS code " +
            "FROM customers c LEFT JOIN c.country " +
            "WHERE c.isActive = true AND (:keyword IS NULL OR " +
            "LOWER(c.id) LIKE :keyword OR LOWER(c.taxNumber) LIKE :keyword OR " +
            "LOWER(c.fullName) LIKE :keyword OR LOWER(c.phone) LIKE :keyword OR " +
            "LOWER(c.email) LIKE :keyword OR LOWER(c.address) LIKE :keyword OR " +
            "LOWER(c.country.dial) LIKE :keyword)")
    Page<CustomerProjection> findAllByKeyword(@Param("keyword") String keyword, Pageable pageable);

}