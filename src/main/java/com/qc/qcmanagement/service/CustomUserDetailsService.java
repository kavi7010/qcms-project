package com.qc.qcmanagement.service;

import com.qc.qcmanagement.model.User;
import com.qc.qcmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        // Ensure ROLE_ prefix
        String dbRole = user.getRole().toUpperCase();
        String role = dbRole.startsWith("ROLE_") ? dbRole : "ROLE_" + dbRole;

        System.out.println("Loaded user: " + user.getUsername() + " with role: " + role);

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword()) // already encoded
                .authorities(role) // attach role properly
                .build();
    }
}
