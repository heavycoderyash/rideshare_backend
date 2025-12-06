package com.yash.uber.service;

import com.yash.uber.dto.AuthResponse;
import com.yash.uber.dto.LoginRequest;
import com.yash.uber.dto.RegisterRequest;
import com.yash.uber.exception.BadRequestException;
import com.yash.uber.model.User;
import com.yash.uber.repository.UserRepository;
import com.yash.uber.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse register(RegisterRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new BadRequestException("username already exists");
        }
        User u = new User(req.getUsername(), passwordEncoder.encode(req.getPassword()), req.getRole());
        userRepository.save(u);
        String token = jwtUtil.generateToken(u.getUsername(), u.getRole());
        return new AuthResponse(token, u.getUsername(), u.getRole());
    }

    public AuthResponse login(LoginRequest req) {
        User user = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new BadRequestException("invalid credentials"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new BadRequestException("invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(token, user.getUsername(), user.getRole());
    }
}
