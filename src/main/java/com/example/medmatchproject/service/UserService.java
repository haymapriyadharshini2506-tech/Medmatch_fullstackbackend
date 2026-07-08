package com.example.medmatchproject.service;

import java.security.Key;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.medmatchproject.entity.UserEntity;
import com.example.medmatchproject.exception.ResourceNotFoundException;
import com.example.medmatchproject.repository.UserRepo;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class UserService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.exp}")
    private long exp;

    @Autowired
    private UserRepo rep1;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Add User
    public UserEntity saveData(UserEntity data) {

        data.setPassword(passwordEncoder.encode(data.getPassword()));

        return rep1.save(data);
    }

    // Get All Users
    public List<UserEntity> getAllData() {
        return rep1.findAll();
    }

    // Get User By ID
    public UserEntity getDataById(Long id) {
        return rep1.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    // Update User
    public UserEntity update(Long id, UserEntity data) {

        UserEntity viewData = rep1.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        viewData.setUsername(data.getUsername());
        viewData.setPassword(passwordEncoder.encode(data.getPassword()));
        viewData.setRole(data.getRole());
        viewData.setFullname(data.getFullname());
        viewData.setEmail(data.getEmail());

        return rep1.save(viewData);
    }

    // Delete User
    public UserEntity delete(Long id) {

        UserEntity ent = rep1.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        rep1.delete(ent);

        return ent;
    }

    // Patch User
    public UserEntity patchUser(Long id, UserEntity data) {

        UserEntity user = rep1.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (data.getUsername() != null)
            user.setUsername(data.getUsername());

        if (data.getPassword() != null)
            user.setPassword(passwordEncoder.encode(data.getPassword()));

        if (data.getRole() != null)
            user.setRole(data.getRole());

        if (data.getFullname() != null)
            user.setFullname(data.getFullname());

        if (data.getEmail() != null)
            user.setEmail(data.getEmail());

        return rep1.save(user);
    }

    // Generate JWT Token
    public String generateToken(String email) {

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + exp))
                .signWith(getKeys())
                .compact();
    }

    private Key getKeys() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
}