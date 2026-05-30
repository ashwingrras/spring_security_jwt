package org.example.spring_security_jwt.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Getter
@Setter
@Slf4j
public class LoginRequest {

    @NotBlank
    private String username;
    @NotBlank
    private String password;
}
