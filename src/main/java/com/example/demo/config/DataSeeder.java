package com.example.demo.config;

import com.example.demo.entity.Role;
import com.example.demo.entity.SystemUser;
import com.example.demo.repository.SystemUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final SystemUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            List<SystemUser> defaultUsers = List.of(
                    SystemUser.builder()
                            .fullName("Admin User")
                            .email("admin@recyclex.com")
                            .password(passwordEncoder.encode("admin123"))
                            .role(Role.ADMIN)
                            .build(),
                    SystemUser.builder()
                            .fullName("Facility Manager")
                            .email("manager@recyclex.com")
                            .password(passwordEncoder.encode("manager123"))
                            .role(Role.FACILITY_MANAGER)
                            .build(),
                    SystemUser.builder()
                            .fullName("Collection Agent")
                            .email("agent@recyclex.com")
                            .password(passwordEncoder.encode("agent123"))
                            .role(Role.COLLECTION_AGENT)
                            .build(),
                    SystemUser.builder()
                            .fullName("Regular User")
                            .email("user@recyclex.com")
                            .password(passwordEncoder.encode("user123"))
                            .role(Role.CONTRIBUTOR)
                            .build()
            );
            userRepository.saveAll(defaultUsers);
            log.info("Default users seeded successfully.");
        }
    }
}
