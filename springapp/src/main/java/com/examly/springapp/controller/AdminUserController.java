package com.examly.springapp.controller;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    private static final Logger logger = LoggerFactory.getLogger(AdminUserController.class);
    private final AdminUserService adminUserService;

    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    @GetMapping
    public ResponseEntity<List<AdminUser>> getAll() {
        logger.info("Fetching all admin users");
        List<AdminUser> adminUsers = adminUserService.getAll();
        logger.info("Found {} admin users", adminUsers.size());
        return ResponseEntity.ok(adminUsers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminUser> getById(@PathVariable Long id) {
        logger.info("Fetching admin user with id: {}", id);
        AdminUser adminUser = adminUserService.getById(id);
        if (adminUser != null) {
            logger.info("Found admin user: {}", adminUser.getUsername());
            return ResponseEntity.ok(adminUser);
        } else {
            logger.warn("Admin user not found with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/create")
    public ResponseEntity<AdminUser> create(@Valid @RequestBody AdminUser adminUser) {
        logger.info("Creating new admin user: {}", adminUser.getUsername());
        AdminUser savedUser = adminUserService.save(adminUser);
        logger.info("Admin user created successfully with id: {}", savedUser.getId());
        return ResponseEntity.ok(savedUser);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminUser> update(@PathVariable Long id, @Valid @RequestBody AdminUser adminUser) {
        logger.info("Updating admin user with id: {}", id);
        AdminUser updated = adminUserService.update(id, adminUser);
        if (updated != null) {
            logger.info("Admin user updated successfully: {}", updated.getUsername());
            return ResponseEntity.ok(updated);
        } else {
            logger.warn("Admin user not found for update with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}