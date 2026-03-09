package com.example.user.service;

import com.example.user.UserRepository;
import com.example.user.model.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user){
        if(user.getUserId() == null || user.getUserId().isEmpty()){
            user.setUserId(generateUserId());
        }
        return userRepository.save(user);
    }

    private String generateUserId() {
        long count = userRepository.count() + 1;
        return String.format("USR%04d", count); // e.g., USR0001
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserByUserId(String userId) {
        return userRepository.findUserByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
    }

    public User updateUser(String userId, User updatedUser) {
        User existingUser = getUserByUserId(userId);
        existingUser.setFullName(updatedUser.getFullName());
        existingUser.setPassword(updatedUser.getPassword());
        existingUser.setRole(updatedUser.getRole());
        return userRepository.save(existingUser);
    }

    public void deleteUser(String userId){
        User deleteUser = getUserByUserId(userId);
        userRepository.delete(deleteUser);
    }
}
