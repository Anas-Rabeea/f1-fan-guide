package com.f1.f1_project.api.service.Impl;
import com.f1.f1_project.api.dto.AuthRequest;
import com.f1.f1_project.api.dto.AuthResponse;
import com.f1.f1_project.api.dto.RegisterRequest;
import com.f1.f1_project.api.entity.user.AppUser;
import com.f1.f1_project.api.entity.user.Role;
import com.f1.f1_project.api.repository.AppUserRepository;
import com.f1.f1_project.api.security.JwtService;
import com.f1.f1_project.api.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }

        AppUser user = AppUser.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);
        String token = jwtService.generateToken(user);
        return new AuthResponse(
                token,
                "User registered successfully!");
    }

    @Override
    public AuthResponse login(AuthRequest request) {

        // set the user to the current securitycontext
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );


        AppUser user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found!"));


        String token = jwtService.generateToken(user);
        return new AuthResponse(token, "Login successful");

    }
}