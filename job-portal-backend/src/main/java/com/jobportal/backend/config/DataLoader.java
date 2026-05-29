package com.jobportal.backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.jobportal.backend.entity.Role;
import com.jobportal.backend.entity.User;
import com.jobportal.backend.repository.UserRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UserRepository userRepository,
                      PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        createAdminUser();
    }

    private void createAdminUser() {
        // Check if admin already exists
        String adminEmail = "admin@jobportal.com";
        
        if (userRepository.findByEmail(adminEmail).isEmpty()) {
            User admin = new User();
            admin.setName("System Administrator");
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode("Admin@123"));
            admin.setRole(Role.ADMIN);
            
            userRepository.save(admin);
            
            System.out.println("==========================================");
            System.out.println("✅ ADMIN USER CREATED SUCCESSFULLY!");
            System.out.println("📧 Email: admin@jobportal.com");
            System.out.println("🔑 Password: Admin@123");
            System.out.println("👑 Role: ADMIN");
            System.out.println("==========================================");
        } else {
            System.out.println("ℹ️  Admin user already exists. Skipping creation.");
        }
    }
}