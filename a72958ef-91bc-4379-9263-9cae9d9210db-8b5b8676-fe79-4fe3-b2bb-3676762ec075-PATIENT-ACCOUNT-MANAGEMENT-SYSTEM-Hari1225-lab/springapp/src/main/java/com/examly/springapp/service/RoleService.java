package com.examly.springapp.service;

import com.examly.springapp.model.Role;
import java.util.List;

public interface RoleService {
    Role addRole(Role role);
    List<Role> getAllRoles();
    Role getRoleById(Long id);
    Role updateRole(Long id, Role role);
}
