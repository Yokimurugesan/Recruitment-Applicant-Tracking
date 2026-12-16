
package com.ats.auth.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

// flow for hashing
// RegisterRequest (org password) -> PasswordConfig + BCrypt (hashed password)
//-> AuthService (Saves the user with the password hash) -> AuthResponse
// (Returns safe user information and eventually a JWT)
