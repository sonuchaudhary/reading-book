
package com.bookverse.backend.controller;

import com.bookverse.backend.entity.User;
import com.bookverse.backend.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Signup API
    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        return userService.signup(user);
    }

    // Login API
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return userService.login(
                user.getEmail(),
                user.getPassword()
        );
    }
}
