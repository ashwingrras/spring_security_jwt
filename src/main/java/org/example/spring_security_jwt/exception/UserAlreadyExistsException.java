package org.example.spring_security_jwt.exception;

public class UserAlreadyExistsException
        extends RuntimeException {

    public UserAlreadyExistsException(
            String message) {

        super(message);
    }
}
