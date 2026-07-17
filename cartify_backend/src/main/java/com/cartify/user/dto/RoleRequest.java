package com.cartify.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoleRequest {

    @NotBlank(message="Role name is required")
    @Size(min=1, max=30,message = "Role name must not exceed 30 characters")
    private String roleName;

    @NotBlank(message="Role description is required")
    @Size(max=255,message = "Role description must not exists 255 characters")
    private String roleDescription;
}
