package com.example.employee;

import com.example.employee.model.Employee;
import com.example.user.model.User;
import jakarta.validation.constraints.Email;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(@Email String email);
    Optional<Employee> findByUser_UserId(String userId);



    void deleteByUser_UserId(String userId);
    boolean existsByUser_UserId(String userId);
}
