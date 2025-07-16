package tipone.buone.api.vehiclemanagement.config.initializers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import tipone.buone.api.vehiclemanagement.enums.RoleType;
import tipone.buone.api.vehiclemanagement.models.entities.Account;
import tipone.buone.api.vehiclemanagement.models.entities.Role;
import tipone.buone.api.vehiclemanagement.repositories.AccountRepository;
import tipone.buone.api.vehiclemanagement.services.PasswordService;
import tipone.buone.api.vehiclemanagement.services.RoleService;

import java.util.Objects;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class ApplicationInitialize implements CommandLineRunner {
    @Value("${EMAIL_ADMIN}")
    private String email;

    @Value("${PASSWORD_ADMIN}")
    private String password;

    private final AccountRepository accountRepository;
    private final RoleService roleService;
    private final PasswordService passwordService;

    @Override
    public void run(String... args) throws Exception {
        if (accountRepository.findByEmail(email).isPresent())
            return;
        if (accountRepository.existsByRoles_Name(RoleType.ADMIN))
            return;
        Role role = roleService.getByType(RoleType.ADMIN).orElse(null);
        Account account = new Account();
        account.setEmail(email);
        account.setPassword(passwordService.encryptPassword(password));
        account.setActive(true);
        account.setRoles(Set.of(Objects.requireNonNull(role)));
        accountRepository.save(account);
    }
}
