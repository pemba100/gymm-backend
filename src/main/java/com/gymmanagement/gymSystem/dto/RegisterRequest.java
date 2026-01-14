package com.gymmanagement.gymSystem.dto;
import lombok.Data;

    @Data
    public class RegisterRequest {
        private String username;  // maps to fullName
        private String email;
        private String phone;
        private String password;
    }


