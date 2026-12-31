package edu.icet.controller;

import edu.icet.configuration.JwtService;
import edu.icet.model.dto.auth.AuthResponse;
import edu.icet.model.dto.auth.LoginRequest;
import edu.icet.model.entity.employee.EmployeeEntity;
import edu.icet.repository.custom.EmployeeDao;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class AuthController {
    private final EmployeeDao employeeDao;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        EmployeeEntity employee = employeeDao.findByEmail(request.email()).orElse(null);
        if (employee == null || Boolean.TRUE.equals(employee.getIsDisable()) || !passwordMatches(request.password(), employee)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
        AuthResponse response = response(employee);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        EmployeeEntity employee = employeeDao.findByEmail(authentication.getName()).orElse(null);
        if (employee == null || Boolean.TRUE.equals(employee.getIsDisable())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(response(employee).employee());
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        return ResponseEntity.noContent().build();
    }

    private boolean passwordMatches(String supplied, EmployeeEntity employee) {
        String stored = employee.getPassWord();
        if (stored == null) return false;
        boolean matches;
        if (stored.startsWith("$2a$") || stored.startsWith("$2b$") || stored.startsWith("$2y$")) {
            matches = passwordEncoder.matches(supplied, stored);
        } else {
            matches = stored.equals(supplied);
            if (matches) {
                employee.setPassWord(passwordEncoder.encode(supplied));
                employeeDao.save(employee);
            }
        }
        return matches;
    }

    private AuthResponse response(EmployeeEntity employee) {
        AuthResponse.AuthenticatedEmployee employeeDto =
                new AuthResponse.AuthenticatedEmployee(employee.getId(), employee.getName(), employee.getEmail(), employee.getRole());
        return new AuthResponse(jwtService.generateAccessToken(employee), employeeDto);
    }
}
