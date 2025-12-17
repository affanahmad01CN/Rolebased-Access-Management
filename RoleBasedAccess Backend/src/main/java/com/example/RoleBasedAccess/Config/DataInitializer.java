package com.example.RoleBasedAccess.Config;

import com.example.RoleBasedAccess.Model.Role;
import com.example.RoleBasedAccess.Model.User;
import com.example.RoleBasedAccess.Repo.RoleRepository;
import com.example.RoleBasedAccess.Repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Initializing default roles and users...");

        // Create default roles
        createRoleIfNotFound(Role.ERole.ROLE_USER);
        createRoleIfNotFound(Role.ERole.ROLE_ADMIN);
        createRoleIfNotFound(Role.ERole.ROLE_MODERATOR);

        // Create admin user if not exists
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));

            Set<Role> adminRoles = new HashSet<>();
            Role adminRole = roleRepository.findByName(Role.ERole.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("Error: Role ADMIN not found."));
            adminRoles.add(adminRole);
            admin.setRoles(adminRoles);

            userRepository.save(admin);
            System.out.println("✓ Admin user created: admin / admin123");
        }

        // Create regular user if not exists
        if (!userRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setEmail("user@example.com");
            user.setPassword(passwordEncoder.encode("user123"));

            Set<Role> userRoles = new HashSet<>();
            Role userRole = roleRepository.findByName(Role.ERole.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException("Error: Role USER not found."));
            userRoles.add(userRole);
            user.setRoles(userRoles);

            userRepository.save(user);
            System.out.println("✓ Regular user created: user / user123");
        }

        System.out.println("Initialization completed!");
    }

    private void createRoleIfNotFound(Role.ERole roleName) {
        if (!roleRepository.findByName(roleName).isPresent()) {
            Role role = new Role();
            role.setName(roleName);
            roleRepository.save(role);
            System.out.println("✓ Created role: " + roleName);
        }
    }
}