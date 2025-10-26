package com.mpt.journal.controller.api;

import com.mpt.journal.dto.LoginRequestDTO;
import com.mpt.journal.dto.JwtResponse;
import com.mpt.journal.exception.AuthenticationException;
import com.mpt.journal.security.JwtUtils;
import com.mpt.journal.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtils jwtUtils;

    @PostMapping("/signin")
    public CompletableFuture<ResponseEntity<?>> authenticateUser(@Valid @RequestBody LoginRequestDTO loginRequest) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Authentication authentication = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

                SecurityContextHolder.getContext().setAuthentication(authentication);

                UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
                List<String> roles = userDetails.getAuthorities().stream()
                        .map(item -> item.getAuthority())
                        .collect(Collectors.toList());

                List<String> roleNames = roles.stream()
                        .map(role -> role.replace("ROLE_", ""))
                        .collect(Collectors.toList());

                String jwt = jwtUtils.generateJwtToken(userDetails.getUsername(), roleNames);

                return ResponseEntity.ok(new JwtResponse(jwt,
                        userDetails.getId(),
                        userDetails.getUsername(),
                        userDetails.getEmail(),
                        roles));
            } catch (Exception e) {
                throw new AuthenticationException("Ошибка аутентификации: " + e.getMessage());
            }
        });
    }
}