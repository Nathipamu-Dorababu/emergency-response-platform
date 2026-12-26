package com.emergency.platform;

import com.emergency.platform.entity.Role;
import com.emergency.platform.repository.RoleRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class RoleRepositoryTest {

    @Autowired
    private RoleRepository roleRepository;

    @Test
    void testSaveAndRetrieveRole() {

        // Create a test role
        Role role = new Role();
        role.setRoleName("PHASE1_TEST");
        role.setDescription("Temporary database test role");

        // Save the role into MySQL
        Role savedRole = roleRepository.save(role);

        // Retrieve the saved role using its generated ID
        Optional<Role> retrievedRole =
                roleRepository.findById(savedRole.getId());

        // Verify the result
        assertTrue(retrievedRole.isPresent());

        assertEquals(
                "PHASE1_TEST",
                retrievedRole.get().getRoleName()
        );

        System.out.println("Database save and retrieve test passed!");
    }
}