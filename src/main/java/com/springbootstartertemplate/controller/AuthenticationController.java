package com.springbootstartertemplate.controller;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springbootstartertemplate.message.request.LoginForm;
import com.springbootstartertemplate.message.response.JwtResponse;
import com.springbootstartertemplate.security.jwt.JwtProvider;
import com.springbootstartertemplate.security.services.UserPrinciple;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "JWT login endpoint")
public class AuthenticationController extends AbstractController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtProvider jwtProvider;

    /**
     * Authenticates the user and returns a signed JWT token.
     *
     * POST /auth/signin
     * Body: { "email": "user@example.com", "password": "secret" }
     */
    @PostMapping(value = "/signin", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Authenticate and receive a JWT token")
    public ResponseEntity<JwtResponse> signin(@Valid @RequestBody LoginForm loginForm) {
        LOGGER.info("Login attempt for: {}", loginForm.getEmail());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginForm.getEmail(), loginForm.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserPrinciple principal = (UserPrinciple) authentication.getPrincipal();
        String jwt = jwtProvider.generateToken(principal);

        List<String> authorities = principal.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        LOGGER.info("Login successful for: {}", loginForm.getEmail());

        return ResponseEntity.ok(new JwtResponse(
                jwt,
                principal.getEmail(),
                principal.getFirstName(),
                principal.getLastName(),
                principal.getUserLanguage(),
                authorities
        ));
    }
}
