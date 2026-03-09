package com.example.employee.model;

import com.example.user.Role;
import com.example.user.model.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(
        name = "employee",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_employees_user", columnNames = {"user_Id"}),
                @UniqueConstraint(name = "uk_employees_email", columnNames = {"email"})
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(
            name = "user_Id",
            referencedColumnName = "id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_employee_user")
    )
    private User user;

    @NotBlank
    @Email
    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @Column(name = "phone", length = 10)
    @Size(min = 10, max = 10)
    private String phone;

    @Column(name = "address")
    private String address;


//    @Enumerated(EnumType.STRING)
//    @Column(name = "role", nullable = false, length = 20)
//    private Role role = Role.EMPLOYEE;
}
