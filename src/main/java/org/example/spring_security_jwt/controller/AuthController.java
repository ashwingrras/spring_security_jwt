package org.example.spring_security_jwt.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.spring_security_jwt.dto.AuthResponse;
import org.example.spring_security_jwt.dto.LoginRequest;
import org.example.spring_security_jwt.dto.RegisterRequest;
import org.example.spring_security_jwt.entity.User;
import org.example.spring_security_jwt.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    private final AuthenticationManager
            authenticationManager;

    @PostMapping("/register")
    public String register(
            @Valid  @RequestBody RegisterRequest request) {

        authService.register(request);

        return "User Registered";
    }

    @PostMapping("/login")
    public AuthResponse login(
            @Valid @RequestBody LoginRequest request) {
        System.out.println(" at login controller");
        Authentication auth =
                authenticationManager.authenticate(

                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );
        System.out.println(" after user authenticate ");
        // here user object get
        UserDetails user =
                (UserDetails) auth.getPrincipal();
        System.out.println(" now generating token ");
        String token =
                authService.login(
                        User.builder()
                                .username(
                                        user.getUsername())
                                .build()
                );

        return new AuthResponse(token);
    }
}