package com.gymmanagement.gymSystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/trainer")
public class TrainerController {

    @GetMapping("/dashboard")
    public String trainerDashboard() {
        return "Welcome to Trainer Dashboard";
    }
}
