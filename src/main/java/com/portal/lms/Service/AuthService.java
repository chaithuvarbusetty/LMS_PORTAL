package com.portal.lms.Service;

import com.portal.lms.DTOS.AuthRequest;
import com.portal.lms.DTOS.AuthResponse;
import com.portal.lms.Model.Role;
import com.portal.lms.Model.Users;
import com.portal.lms.Repository.RoleRepository;
import com.portal.lms.Repository.UserRepository;
import com.portal.lms.security.JwtUtils;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service

public class AuthService {
    private  UserRepository userRepository;
    private  RoleRepository roleRepository;
    private  PasswordEncoder passwordEncoder;
    private  AuthenticationManager authenticationManager;
    private  JwtUtils jwtUtils;

    public AuthService(UserRepository ur, RoleRepository rr, PasswordEncoder pe, AuthenticationManager am, JwtUtils ju){
        this.userRepository = ur; this.roleRepository = rr; this.passwordEncoder = pe; this.authenticationManager = am; this.jwtUtils = ju;
    }

    public AuthResponse register(AuthRequest req, String roleName){
        if (userRepository.findByEmail(req.getEmail()).isPresent()) throw new RuntimeException("Email exists");
        Users u = new Users();
        u.setEmail(req.getEmail());
        u.setFullName(req.getFullName());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        Role role = roleRepository.findByName(roleName).orElseThrow();
        u.setRoles(Set.of(role));
        userRepository.save(u);
        String token = jwtUtils.generateToken(u.getEmail(), List.of(role.getName()));
        return new AuthResponse(token, u.getEmail());
    }

    public AuthResponse login(AuthRequest req){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        Users u = userRepository.findByEmail(req.getEmail()).orElseThrow();
        List<String> roles = u.getRoles().stream().map(Role::getName).toList();
        String token = jwtUtils.generateToken(u.getEmail(), roles);
        return new AuthResponse(token, u.getEmail());
    }

    public List<Users> getAllStudents() {
        return userRepository.findByRoles_Name("ROLE_STUDENT");
    }

    public @Nullable List<Users> getAllInstructors() {
        return userRepository.findByRoles_Name("ROLE_INSTRUCTOR");
    }
}
