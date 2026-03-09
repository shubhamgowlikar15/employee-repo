package com.example.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmployeeDTO {



    @NotBlank
    private String userId;

    @NotBlank
    private String fullName;

    @NotBlank
    @Email
    private String email;

    @Size(min = 10, max = 10)
    private String phone;

    private String address;

}
