package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.AdminUser;

public interface AdminUserService {
    List<AdminUser> getAll();
    AdminUser getById(Long id);
    AdminUser save(AdminUser adminUser);
    AdminUser update(Long id, AdminUser adminUser);
}