package com.EdWhitwellDev.ChatWorld.auth;

public record LoginResponse (
        String email,
        String token

) {
    public LoginResponse {
        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException("Token cannot be null or blank");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or blank");
        }
    }
}
