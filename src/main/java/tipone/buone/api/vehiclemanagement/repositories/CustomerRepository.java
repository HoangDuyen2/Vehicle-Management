package tipone.buone.api.vehiclemanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tipone.buone.api.vehiclemanagement.models.entities.Customer;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {
    Optional<Customer> findByTaxNumber(String taxNumber);
    Optional<Customer> findByFullName(String fullName);
    Optional<Customer> findByPhone(String phone);
    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByIdAndIsActiveTrue(String id);
    @Query("SELECT c FROM customers c JOIN FETCH c.country WHERE c.id = :id AND c.isActive = true")
    Optional<Customer> findByIdWithCountry(@Param("id") String id);
    @Query(value = """
                SELECT
                    CASE
                        WHEN EXISTS (
                            SELECT 1 FROM customers c WHERE c.id <> :currentId AND c.email = :email AND :email IS NOT NULL
                        ) THEN 'EMAIL'
                        WHEN EXISTS (
                            SELECT 1 FROM customers c WHERE c.id <> :currentId AND c.phone = :phone AND :phone IS NOT NULL
                        ) THEN 'PHONE'
                        ELSE 'NONE'
                    END
            """, nativeQuery = true)
    String checkDuplicateFields(@Param("currentId") String currentId,
                                @Param("email") String email,
                                @Param("phone") String phone);
}