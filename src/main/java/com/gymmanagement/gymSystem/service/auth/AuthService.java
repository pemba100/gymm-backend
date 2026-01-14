//package com.gymmanagement.gymSystem.service.auth;
//import com.gymmanagement.gymSystem.dto.AuthResponse;
//import com.gymmanagement.gymSystem.dto.LoginRequest;
//import com.gymmanagement.gymSystem.dto.RegisterRequest;
//import com.gymmanagement.gymSystem.entity.User;
//import com.gymmanagement.gymSystem.repository.UserRepository;
//import com.gymmanagement.gymSystem.util.JwtUtil;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class AuthService {
//
//    private final UserRepository userRepository;
//    private final JwtUtil jwtUtil;
//    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//
//    // Registration: no token, just a message
//    public String register(RegisterRequest req) {
//        if (userRepository.existsByEmail(req.getEmail())) {
//            return "Email already exists";
//        }
//
//        User user = new User();
//        user.setFullName(req.getUsername());
//        user.setEmail(req.getEmail());
//        user.setPhone(req.getPhone());
//        user.setPassword(passwordEncoder.encode(req.getPassword()));
//
//        // ✅ ADD ONLY THIS PART
//        if (userRepository.count() == 0) {
//            user.setRole("ADMIN");   // First user becomes ADMIN
//        } else {
//            user.setRole("USER");    // Others become USER
//        }
//        // ✅ END
//
//        userRepository.save(user);
//        return "Registration successful";
//    }
//
//    // Login:
//    public AuthResponse login(LoginRequest req) {
//        User user = userRepository.findByEmail(req.getEmail()).orElse(null);
//        if (user == null)
//            return new AuthResponse("User not found", null);
//
//        if (!passwordEncoder.matches(req.getPassword(), user.getPassword()))
//            return new AuthResponse("Incorrect password", null);
//
//        // Include role in token
//        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
//        return new AuthResponse("Login successful", token);
//    }
//}
package com.gymmanagement.gymSystem.service.auth;

import com.gymmanagement.gymSystem.dto.AuthResponse;
import com.gymmanagement.gymSystem.dto.LoginRequest;
import com.gymmanagement.gymSystem.dto.RegisterRequest;
import com.gymmanagement.gymSystem.entity.User;
import com.gymmanagement.gymSystem.repository.UserRepository;
import com.gymmanagement.gymSystem.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Registration: no token, just a message
    public String register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            return "Email already exists";
        }

        User user = new User();
        user.setFullName(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPhone(req.getPhone());
        user.setPassword(passwordEncoder.encode(req.getPassword()));

        // ✅ Add role: first user is ADMIN, others USER
        if (userRepository.count() == 0) {
            user.setRole("ADMIN");
        } else {
            user.setRole("USER");
        }

        userRepository.save(user);
        return "Registration successful";
    }

    // Login
    public AuthResponse login(LoginRequest req) {
        User user = userRepository.findByEmail(req.getEmail()).orElse(null);

        if (user == null) {
            return new AuthResponse("User not found", null, null, null);
        }

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            return new AuthResponse("Incorrect password", null, null, null);
        }

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

        // Return full response including username and role
        return new AuthResponse(
                "Login successful",  // message
                token,              // token
                user.getFullName(), // username
                user.getRole()      // role
        );
    }
}
