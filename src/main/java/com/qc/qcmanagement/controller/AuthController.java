package com.qc.qcmanagement.controller;

import com.qc.qcmanagement.model.User;
import com.qc.qcmanagement.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;



import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

        @GetMapping("/auth")
        public String authPage() {
            return "auth"; // resolves to templates/auth.html
        }

    // --- Registration ---
    @PostMapping("/register")
    public String registerUser(@RequestParam String email,
                               @RequestParam String username,
                               @RequestParam String password,
                               @RequestParam String role) {
        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password)); // encode password
        user.setRole(role.toUpperCase()); // MANAGER or INSPECTOR

        userRepository.save(user);
        return "redirect:/auth.html"; // back to login page
    }
    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            HttpSession session) {
        User user = userRepository.findByUsername(username);

        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            session.setAttribute("loggedInUser", user);

            // Attach role with ROLE_ prefix
            String role = "ROLE_" + user.getRole().toUpperCase();

            // Debug log
            System.out.println("Logged in user: " + username + " with role: " + role);

            if ("ROLE_MANAGER".equals(role)) {
                return "redirect:/dashboard.html";
            } else if ("ROLE_INSPECTOR".equals(role)) {
                return "redirect:/production.html";
            } else {
                return "redirect:/auth.html?error=role";
            }
        }

        return "redirect:/auth.html?error=true";
    }


}
