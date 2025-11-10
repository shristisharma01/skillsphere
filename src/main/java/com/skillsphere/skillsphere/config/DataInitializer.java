package com.skillsphere.skillsphere.config;
import com.skillsphere.skillsphere.model.Role;
import com.skillsphere.skillsphere.model.User;
import com.skillsphere.skillsphere.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if admin already exists
        String adminEmail = "shri@gmail.com";
        if (!userRepository.findByEmail(adminEmail).isPresent()) {
            User admin = new User();
            admin.setFullName("Shri Sharma");
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode("Shri@07"));
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);
            System.out.println("Admin account created: " + adminEmail + " / Shri@07");
        } else {
            System.out.println("Admin already exists: " + adminEmail);
        }
    }
}

