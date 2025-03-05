package com.example.hospital.hospital_management_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.hospital.hospital_management_system.model.User;
import com.example.hospital.hospital_management_system.repository.UserRepository;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;  
    
    @Autowired
    private PasswordEncoder passwordEncoder;  

    @PostMapping("/user/register")
    public String registerUser(@ModelAttribute User user) {
      
        if (userRepository.findByUsername(user.getUsername()) != null) {
           
            return "registrationError"; 
        }

       
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        
        userRepository.save(user);

        
        return "registrationSuccess";
    }
}