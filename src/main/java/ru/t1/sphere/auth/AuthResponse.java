package ru.t1.sphere.auth;

public record AuthResponse(
        String token,
        String tokenType,
        String username
) {
}
