package org.example.spring_security_jwt.service;

import lombok.RequiredArgsConstructor;
import org.example.spring_security_jwt.dto.RegisterRequest;
import org.example.spring_security_jwt.entity.Role;
import org.example.spring_security_jwt.entity.User;
import org.example.spring_security_jwt.exception.UserAlreadyExistsException;
import org.example.spring_security_jwt.repository.UserRepository;
import org.example.spring_security_jwt.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public void register(RegisterRequest request) {

        if(userRepository
                .findByUsername(request.getUsername())
                .isPresent()) {

            throw new UserAlreadyExistsException(
                    "Username already exists"
            );
        }
        //
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .role(Role.ROLE_USER)
                .build();

        userRepository.save(user);
    }

    public String login(User user) {

        return jwtService.generateToken(
                user.getUsername()
        );
    }
}