package org.example.spring_security_jwt.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank(message = "Username is required")
    private String username;
    @Size(
            min = 4,
            message = "Password must be at least 4 characters"
    )
    private String password;
    @Email(message = "Invalid email")
    private String email;
}
