package com.example.admin.controller;

import com.example.admin.model.Admin;
import com.example.admin.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("api/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;

    public AdminController(AdminService adminService) {this.adminService = adminService;}

    @GetMapping("/{userId}")
    public Admin getAdminByAdminId(@PathVariable String adminId){
        return adminService.getAdminByAdminId(adminId);
    }

    @GetMapping("/all")
    public List<Admin> getAllAdmins(){
        return adminService.getAllAdmins();
    }

    @PostMapping("/create/{userId}")
    public Admin create(@PathVariable String userId) {
        return adminService.createAdmin(userId);
    }


    @PutMapping("/update/{userId}")
    public Admin update(@PathVariable String userId){
        return adminService.updateAdmin(userId);
    }

    @DeleteMapping("/delete/{userId}")
    public void deleteAdmin(@PathVariable("userId") String userId){
        adminService.deleteAdmin(userId);
    }

}
