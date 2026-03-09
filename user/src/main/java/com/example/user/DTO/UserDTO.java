package com.example.user.DTO;

import com.example.user.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO {

    private Long id;

    @NotBlank
    private String userId;

    @NotBlank
    private String fullName;

    @NotBlank
    @Size(min = 4, max = 4)
    private String password;

    private Role role;
}
