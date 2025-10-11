package ru.kata.spring.boot_security.demo.configs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.kata.spring.boot_security.demo.model.Role;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.repositories.RoleRepository;
import ru.kata.spring.boot_security.demo.repositories.UserRepository;

import javax.annotation.PostConstruct;
import java.util.Set;

@Component
public class Initializer {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Autowired
    public Initializer(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }


    @PostConstruct
    private void initUsers() {
        userRepository.deleteAll();
        roleRepository.deleteAll();

        Role adminRole = new Role("ROLE_ADMIN");
        Role userRole = new Role("ROLE_USER");

        roleRepository.save(adminRole);
        roleRepository.save(userRole);

        User admin = new User();
        admin.setFirstName("admin");
        admin.setLastName("admin");
        admin.setEmail("admin@mail.com");
        admin.setPassword(passwordEncoder.encode("admin"));
        admin.setAge(30);
        admin.setRoles(Set.of(adminRole, userRole));

        userRepository.save(admin);
        System.out.println("Admin user created: admin/admin");

        User testUser = new User();
        testUser.setFirstName("user");
        testUser.setLastName("user");
        testUser.setEmail("user@mail.com");
        testUser.setPassword(passwordEncoder.encode("user"));
        testUser.setAge(25);
        testUser.setRoles(Set.of(userRole));

        userRepository.save(testUser);
        System.out.println("Test user created: user/user");
    }
}