package com.EdWhitwellDev.ChatWorld.auth;

import com.EdWhitwellDev.ChatWorld.user.UserDTO;
import com.EdWhitwellDev.ChatWorld.user.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;

    private final UserDetailsServiceImpl userDetailsService;

    public AuthController(AuthenticationManager authenticationManager, UserDetailsServiceImpl service) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = service;

    }

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> createUser(@RequestBody @Valid SignupRequest dto) {
        System.out.println("Creating user: " + dto);
        return ResponseEntity.ok(userDetailsService.createUser(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        System.out.println("Logging in user: " + request.email());
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        System.out.println("Authentication successful for user: " + request.email());
        String token = JwtHelper.generateToken(request.email());
        System.out.println("Generated token for user: " + request.email());
        return ResponseEntity.ok(new LoginResponse(request.email(), token));
    }
}
