package com.gymmanagement.gymSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String message;
    private String token; // JWT token, null if login fails
    private String username;
    private String role;

}
