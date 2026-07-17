package com.cartify.user.service;

import com.cartify.user.dto.RoleRequest;
import com.cartify.user.dto.RoleResponse;

public interface RoleService {
    RoleResponse createRole(RoleRequest request);
}
