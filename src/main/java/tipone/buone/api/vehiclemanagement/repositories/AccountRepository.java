package tipone.buone.api.vehiclemanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tipone.buone.api.vehiclemanagement.models.entities.Account;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, String> {
    Optional<Account> findByEmail(String email);
    @Query("SELECT a FROM Account a JOIN FETCH a.roles WHERE a.email = :email")
    Optional<Account> findByEmailWithRoles(@Param("email") String email);
    boolean existsByEmail(String email);
    @Query("SELECT a FROM Account a WHERE a.email = :email AND a.isActive = :isActive")
    Optional<Account> findByEmailAndIsActive(@Param("email") String email, @Param("isActive") Boolean isActive);
}
