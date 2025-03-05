package com.example.hospital.hospital_management_system.service;

import com.example.hospital.hospital_management_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       
        com.example.hospital.hospital_management_system.model.User customUser = userRepository.findByUsername(username);

        
        if (customUser == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

       
        return new org.springframework.security.core.userdetails.User(
                customUser.getUsername(),
                customUser.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(customUser.getRole()))
        );
    }
}
