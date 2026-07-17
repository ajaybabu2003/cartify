package com.cartify.user.serviceimpl;

import com.cartify.exception.RoleAlreadyExistsException;
import com.cartify.user.dto.RoleRequest;
import com.cartify.user.dto.RoleResponse;
import com.cartify.user.entity.Role;
import com.cartify.user.repository.RoleRepository;
import com.cartify.user.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;

    @Override
    public RoleResponse createRole(RoleRequest request) {
        if(roleRepository.findByRoleName(request.getRoleName()).isPresent()){
            throw new RoleAlreadyExistsException("Role with name '"+request.getRoleName()+"' already exists");
        }
        Role  role = Role.builder()
                .roleName(request.getRoleName())
                .roleDescription(request.getRoleDescription())
                .build();

        Role savedRole = roleRepository.save(role);
        return RoleResponse.builder()
                .roleId(savedRole.getRoleId())
                .roleName(savedRole.getRoleName())
                .roleDescription(savedRole.getRoleDescription())
                .build();
    }
}
