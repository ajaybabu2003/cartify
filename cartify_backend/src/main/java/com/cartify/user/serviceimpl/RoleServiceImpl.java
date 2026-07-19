package com.cartify.user.serviceimpl;

import com.cartify.exception.RoleAlreadyExistsException;
import com.cartify.exception.RoleNotFoundException;
import com.cartify.user.dto.RoleRequest;
import com.cartify.user.dto.RoleResponse;
import com.cartify.user.entity.Role;
import com.cartify.user.repository.RoleRepository;
import com.cartify.user.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public RoleResponse createRole(RoleRequest request) {

        if (roleRepository.findByRoleName(request.getRoleName()).isPresent()) {
            throw new RoleAlreadyExistsException(
                    "Role with name '" + request.getRoleName() + "' already exists");
        }

        Role role = Role.builder()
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

    @Override
    public List<RoleResponse> getAllRoles() {

        List<Role> roles = roleRepository.findAll();

        return roles.stream()
                .map(role -> RoleResponse.builder()
                        .roleId(role.getRoleId())
                        .roleName(role.getRoleName())
                        .roleDescription(role.getRoleDescription())
                        .build())
                .toList();
    }

    @Override
    public RoleResponse updateRole(Long roleId, RoleRequest request) {

        // Find the existing role
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new RoleNotFoundException("Role with id " + roleId + " not found"));

        // Check whether another role already has the same name
        Optional<Role> existingRole = roleRepository.findByRoleName(request.getRoleName());

        if (existingRole.isPresent()
                && !existingRole.get().getRoleId().equals(roleId)) {

            throw new RoleAlreadyExistsException(
                    "Role with name '" + request.getRoleName() + "' already exists");
        }

        // Update the role
        role.setRoleName(request.getRoleName());
        role.setRoleDescription(request.getRoleDescription());

        // Save updated role
        Role updatedRole = roleRepository.save(role);

        // Convert Entity to Response DTO
        return RoleResponse.builder()
                .roleId(updatedRole.getRoleId())
                .roleName(updatedRole.getRoleName())
                .roleDescription(updatedRole.getRoleDescription())
                .build();
    }

    @Override
    public RoleResponse getRoleById(Long roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RoleNotFoundException("Role with id " + roleId + " not found"));
        return RoleResponse.builder()
                .roleId(role.getRoleId())
                .roleName(role.getRoleName())
                .roleDescription(role.getRoleDescription())
                .build();
    }

    @Override
    public void deleteRole(Long roleId) {
        Role role=roleRepository.findById(roleId)
                .orElseThrow(() -> new RoleNotFoundException("Role with id " + roleId + " not found"));
        roleRepository.delete(role);
    }
}