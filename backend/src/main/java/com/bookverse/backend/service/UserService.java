
package com.bookverse.backend.service;

import com.bookverse.backend.entity.User;
import com.bookverse.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Signup
    public String signup(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already registered!";
        }

        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);

        return "Registration successful!";
    }

    // Login
    public String login(String email, String password) {

    User user = userRepository.findByEmail(email).orElse(null);

    if (user == null) {
        return "Invalid email or password!";
    }

    if (encoder.matches(password, user.getPassword())) {
        return "SUCCESS:" + user.getName();
    }

    return "Invalid email or password!";
}
}
