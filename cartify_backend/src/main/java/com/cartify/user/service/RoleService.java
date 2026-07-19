package com.cartify.user.service;

import com.cartify.user.dto.RoleRequest;
import com.cartify.user.dto.RoleResponse;

import java.util.List;

public interface RoleService {
    RoleResponse createRole(RoleRequest request);
    List<RoleResponse> getAllRoles();
    RoleResponse updateRole(Long roleId,RoleRequest request);
    RoleResponse getRoleById(Long roleId);
    void deleteRole(Long roleId);
}
