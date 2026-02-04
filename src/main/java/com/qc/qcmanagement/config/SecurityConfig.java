package com.qc.qcmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // disable CSRF
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/**").permitAll()   // allow API calls
                        .requestMatchers("/login").permitAll()    // allow login page
                        .anyRequest().authenticated()             // everything else needs login
                )
                .formLogin(form -> form.permitAll())          // use default login page
                .logout(logout -> logout.permitAll());        // allow logout
        return http.build();
    }
}
