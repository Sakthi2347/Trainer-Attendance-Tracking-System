package com.examly.springapp.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    private static final Logger logger = LoggerFactory.getLogger(AdminUserServiceImpl.class);
    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminUserServiceImpl(AdminUserRepository adminUserRepository, PasswordEncoder passwordEncoder) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<AdminUser> getAll() {
        logger.debug("Executing: getAll");
        List<AdminUser> users = adminUserRepository.findAll();
        users.forEach(user -> user.setPassword(null));
        logger.debug("Completed: getAll - Found {} users", users.size());
        return users;
    }

    @Override
    public AdminUser getById(Long id) {
        logger.debug("Executing: getById with id: {}", id);
        AdminUser user = adminUserRepository.findById(id).orElse(null);
        if (user != null) {
            user.setPassword(null);
        }
        logger.debug("Completed: getById");
        return user;
    }

    @Override
    public AdminUser save(AdminUser adminUser) {
        logger.debug("Executing: save");
        if (adminUser.getPassword() != null && !adminUser.getPassword().isEmpty()) {
            String rawPassword = adminUser.getPassword();
            adminUser.setPassword(passwordEncoder.encode(rawPassword));
        }
        AdminUser savedUser = adminUserRepository.save(adminUser);
        savedUser.setPassword(null);
        logger.debug("Completed: save");
        return savedUser;
    }

    @Override
    public AdminUser update(Long id, AdminUser adminUser) {
        logger.debug("Executing: update with id: {}", id);
        if (adminUserRepository.existsById(id)) {
            adminUser.setId(id);
            if (adminUser.getPassword() != null && !adminUser.getPassword().isEmpty()) {
                String rawPassword = adminUser.getPassword();
                adminUser.setPassword(passwordEncoder.encode(rawPassword));
            }
            AdminUser updatedUser = adminUserRepository.save(adminUser);
            updatedUser.setPassword(null);
            logger.debug("Completed: update");
            return updatedUser;
        }
        logger.debug("Completed: update - User not found");
        return null;
    }
}