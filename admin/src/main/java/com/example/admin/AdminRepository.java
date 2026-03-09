package com.example.admin;

import com.example.admin.model.Admin;
import com.example.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByUser_UserId(String userId);

    boolean existsByUser_UserId(String userId);

    void deleteByUser_UserId(String userId);

}
