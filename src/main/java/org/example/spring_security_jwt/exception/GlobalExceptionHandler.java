package org.example.spring_security_jwt.exception;

import org.example.spring_security_jwt.dto.ErrorResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.BadCredentialsException;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /*
     * Validation Errors
     */
    @ExceptionHandler(
            MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>>
    handleValidationException(
            MethodArgumentNotValidException ex) {
        System.out.println(" at handleValidationException");
        Map<String, String> errors =
                new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->

                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        return ResponseEntity
                .badRequest()
                .body(errors);
    }

    /*
     * User Exists
     */
    @ExceptionHandler(
            UserAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse>
    handleUserAlreadyExists(
            UserAlreadyExistsException ex) {
        System.out.println(" at handleUserAlreadyExists");
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(

                        ErrorResponse.builder()
                                .timestamp(
                                        LocalDateTime.now())
                                .status(409)
                                .error("Conflict")
                                .message(ex.getMessage())
                                .build()
                );
    }

    /*
     * Resource Not Found
     */
    @ExceptionHandler(
            ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse>
    handleNotFound(
            ResourceNotFoundException ex) {
        System.out.println(" at handleNotFound");
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(

                        ErrorResponse.builder()
                                .timestamp(
                                        LocalDateTime.now())
                                .status(404)
                                .error("Not Found")
                                .message(ex.getMessage())
                                .build()
                );
    }

    /*
     * Invalid Login
     */
    @ExceptionHandler(
            BadCredentialsException.class)
    public ResponseEntity<ErrorResponse>
    handleBadCredentials(
            BadCredentialsException ex) {
        System.out.println(" at handleBadCredentials");
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(

                        ErrorResponse.builder()
                                .timestamp(
                                        LocalDateTime.now())
                                .status(401)
                                .error("Unauthorized")
                                .message(
                                        "Invalid username or password"
                                )
                                .build()
                );
    }

    /*
     * Generic Exception
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse>
    handleException(Exception ex) {
        System.out.println(" at handleException");
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(

                        ErrorResponse.builder()
                                .timestamp(
                                        LocalDateTime.now())
                                .status(500)
                                .error("Internal Server Error")
                                .message(ex.getMessage())
                                .build()
                );
    }
}
