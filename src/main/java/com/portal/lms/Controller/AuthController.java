package com.portal.lms.Controller;

import com.portal.lms.DTOS.AuthRequest;
import com.portal.lms.DTOS.AuthResponse;
import com.portal.lms.Model.Users;
import com.portal.lms.Service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private  AuthService authService;
    public AuthController(AuthService a){ this.authService = a; }

    @PostMapping("/register/student")
    public ResponseEntity<AuthResponse> registerStudent(@RequestBody AuthRequest req){
        return ResponseEntity.ok(authService.register(req, "ROLE_STUDENT"));
    }

    @PostMapping("/register/instructor")
    public ResponseEntity<AuthResponse> registerInstructor(@RequestBody AuthRequest req){
        return ResponseEntity.ok(authService.register(req, "ROLE_INSTRUCTOR"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req){
        return ResponseEntity.ok(authService.login(req));
    }

    @GetMapping("/students")
    public ResponseEntity<List<Users>> getAllStudents() {
        return ResponseEntity.ok(authService.getAllStudents());
    }

    @GetMapping("/instructors")
    public ResponseEntity<List<Users>> getAllInstructors() {
        return ResponseEntity.ok(authService.getAllInstructors());
    }
}
