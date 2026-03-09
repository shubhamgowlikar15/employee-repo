package com.example.user.model;

import com.example.user.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users",
uniqueConstraints = @UniqueConstraint(name = "uk_users_userId", columnNames = "user_Id"))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @Column(name = "user_Id", unique = true, nullable = false)
    @NotBlank
    private String userId;

    @Column(name = "fullName", nullable = false)
    @NotBlank
    private String fullName;

    @Column(name = "password")
    @NotBlank
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
}

