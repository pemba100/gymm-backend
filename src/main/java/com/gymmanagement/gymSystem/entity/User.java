package com.gymmanagement.gymSystem.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
public class User {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String fullName;  // maps from username
        private String email;
        private String phone;     // new field
        private String password;
        private String role = "USER"; // default
    }

