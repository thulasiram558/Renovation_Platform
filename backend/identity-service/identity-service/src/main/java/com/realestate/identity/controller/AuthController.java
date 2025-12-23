package com.realestate.identity.controller;

import com.realestate.identity.model.User;
import com.realestate.identity.repository.UserRepository;
import com.realestate.identity.model.UserRole;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public record RegisterRequest(String email, String password, String name, String role){}

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public User register(@RequestBody RegisterRequest request) {
        if (userRepository.findByEmail(request.email()).isPresent()) {
//            throw new RuntimeException("Email already exists");
            throw new IllegalStateException("Email already exists");
        }
        //Convert string role to Enum safely
        UserRole role = UserRole.valueOf(request.role().toUpperCase());

        User newUser = new User(
                request.email(),
//                request.password(),
                passwordEncoder.encode(request.password()),
                request.name(),
                role
        );
        return userRepository.save(newUser);
    }
}