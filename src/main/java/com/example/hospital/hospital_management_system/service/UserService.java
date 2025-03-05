package com.example.hospital.hospital_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.hospital.hospital_management_system.model.User;
import com.example.hospital.hospital_management_system.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    
    public boolean userExists(String username) {
       
        User user = userRepository.findByUsername(username);
        return user != null;  
    }

    
    public boolean validateUserCredentials(String username, String password) {
       
        User user = userRepository.findByUsername(username);
        
       
        if (user == null) {
            return false;
        }

        
        return passwordEncoder.matches(password, user.getPassword());
    }

   
    public void registerUser(User user) {
       
        user.setPassword(passwordEncoder.encode(user.getPassword())); 
        userRepository.save(user);  
    }
}
