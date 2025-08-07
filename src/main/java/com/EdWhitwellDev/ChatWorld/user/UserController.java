package com.EdWhitwellDev.ChatWorld.user;

import com.EdWhitwellDev.ChatWorld.auth.JwtHelper;
import com.EdWhitwellDev.ChatWorld.auth.LoginRequest;
import com.EdWhitwellDev.ChatWorld.auth.LoginResponse;
import com.EdWhitwellDev.ChatWorld.auth.SignupRequest;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@SecurityRequirement(name = "bearerAuth")
public class UserController {
    @Autowired
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        System.out.println("Fetching all users");
        return ResponseEntity.ok(service.getAllUsers());
    }
}
