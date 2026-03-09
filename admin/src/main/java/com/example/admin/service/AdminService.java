package com.example.admin.service;

import com.example.admin.AdminRepository;
import com.example.admin.dto.AdminDTO;
import com.example.admin.model.Admin;
import com.example.user.Role;
import com.example.user.UserRepository;
import com.example.user.model.User;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
@Transactional
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private UserRepository userRepository;


    public Admin getAdminByAdminId(String userId) {
        return adminRepository.findByUser_UserId(userId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Admin createAdmin(String userId) {

        User user = userRepository.findUserByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != Role.ADMIN) {
            throw new RuntimeException("User role is not Admin");
        }

        if(adminRepository.existsByUser_UserId(userId)){
            throw new RuntimeException("User already exists");
        }

        Admin admin = new Admin();
        admin.setUser(user);

        return adminRepository.save(admin);
    }

    public Admin updateAdmin(String userId) {
        Admin admin = getAdminByAdminId(userId);

        if(admin.getUser().getRole() != Role.ADMIN){
            throw new RuntimeException("User role is not Admin");
        }
        return admin;
    }

    public void deleteAdmin(String userId) {
        if(!adminRepository.existsByUser_UserId(userId)){
            throw new RuntimeException("User not found");
        }
    }


}
