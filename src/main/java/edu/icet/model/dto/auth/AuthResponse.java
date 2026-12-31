package edu.icet.model.dto.auth;

import edu.icet.util.UserRole;

public record AuthResponse(String accessToken, AuthenticatedEmployee employee) {
    public record AuthenticatedEmployee(Integer id, String name, String email, UserRole role) {}
}
