package com.example.employee.service;

import com.example.employee.EmployeeRepository;
import com.example.employee.model.Employee;
import com.example.employee.dto.EmployeeDTO;


import com.example.user.UserRepository;
import com.example.user.model.User;
import com.example.user.Role;

import jakarta.transaction.Transactional;
import jakarta.validation.constraints.Email;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeService {

    @Autowired
    public EmployeeRepository employeeRepository;
    @Autowired
    public UserRepository userRepository;

    public Employee getEmployeeByUserId(String userId) {

        User user = userRepository.findUserByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return employeeRepository.findByUser_UserId(userId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public Employee getEmployeeByEmail(@Email String email) {
        return employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found" + email));
    }

    public Employee createEmployee(EmployeeDTO dto) {

        User user = userRepository.findUserByUserId(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != Role.EMPLOYEE) {
            throw new RuntimeException("User is not an EMPLOYEE");
        }

        Employee employee = new Employee();
        employee.setUser(user);
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setAddress(dto.getAddress());

        return employeeRepository.save(employee);
    }
    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public void deleteEmployeeByUserId(String userId) {
        employeeRepository.deleteByUser_UserId(userId);
    }

    public List<Employee> findAllEmployees() {
        return  employeeRepository.findAll();
    }

}




