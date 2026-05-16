package com.bytecorener.wmsapi.Config;

import com.bytecorener.wmsapi.Entity.Role;
import com.bytecorener.wmsapi.Entity.User;
import com.bytecorener.wmsapi.Enum.RoleName;
import com.bytecorener.wmsapi.Repository.RoleRepository;
import com.bytecorener.wmsapi.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataSeederConfig {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner seedData() {
        return args -> {
            Role adminRole = createRole(RoleName.ROLE_ADMIN, "Admin");
            createRole(RoleName.ROLE_WAREHOUSE_MANAGER, "WarehouseManager");
            createRole(RoleName.ROLE_WAREHOUSE_STAFF, "WarehouseStaff");

            if (!userRepository.existsByUsername("admin")) {
                User user = new User();
                user.setFullName("System Admin");
                user.setUsername("admin");
                user.setEmail("admin@wms.local");
                user.setPassword(passwordEncoder.encode("admin123"));
                user.setRole(adminRole);
                user.setActive(true);
                userRepository.save(user);
            }
        };
    }

    private Role createRole(RoleName name, String displayName) {
        return roleRepository.findByName(name).orElseGet(() -> {
            Role role = new Role();
            role.setName(name);
            role.setDisplayName(displayName);
            return roleRepository.save(role);
        });
    }
}
