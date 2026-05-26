package com.ridesplit.service;

import com.ridesplit.dto.AuthResponse;
import com.ridesplit.dto.LoginRequest;
import com.ridesplit.dto.RegisterRequest;
import com.ridesplit.entity.User;
import com.ridesplit.repositories.UserRepository;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;
    private final EmailService emailService;


    @Transactional
    public String register(RegisterRequest request){

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();


        userRepository.save(user);

        emailService.sendEmail(
                user.getEmail(),
                "Welcome to RideSplit!",
                "Hello " + user.getName() + ",\n\nYour account has been created successfully."
        );

        return "User registered successfully";
    }


    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() ->
                new UsernameNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        emailService.sendEmail(
                user.getEmail(),
                "New Login Alert",
                "Hello " + user.getName() + ",\n\nA new login was detected on your RideSplit account."
        );

        return AuthResponse.builder()
                .token(token)
                .build();
    }
}
