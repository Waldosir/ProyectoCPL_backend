package org.caja.ideal.MedicCRUDApplication.configuration;

import org.caja.ideal.MedicCRUDApplication.entity.models.Users;
import org.caja.ideal.MedicCRUDApplication.repository.IUsersRepository;
import org.caja.ideal.MedicCRUDApplication.utils.enums.Role;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class InitialAdminCreator implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(InitialAdminCreator.class);

    @Value("${ADMIN_USER:}")
    private String adminUser;

    @Value("${ADMIN_PASS:}")
    private String adminPass;

    @Autowired
    private IUsersRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        try {
            if (adminUser == null || adminUser.isBlank()) {
                log.info("InitialAdminCreator: ADMIN_USER not set, skipping admin creation");
                return;
            }

            if (repository.existsByUsername(adminUser)) {
                log.info("InitialAdminCreator: admin user already exists: {}", adminUser);
                return;
            }

            Users admin = new Users();
            admin.setUsername(adminUser);
            admin.setPassword(encoder.encode(adminPass == null ? "" : adminPass));
            admin.setRole(Role.ADMINISTRATOR);
            repository.save(admin);
            log.info("InitialAdminCreator: created admin user {}", adminUser);
        } catch (Exception ex) {
            log.error("InitialAdminCreator: error creating admin user", ex);
        }
    }
}
