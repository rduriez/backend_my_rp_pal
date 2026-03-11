package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.LoginRequest;
import com.my_rp_pal.backend_my_rp_pal.model.User;
import com.my_rp_pal.backend_my_rp_pal.service.UserService;
import com.my_rp_pal.backend_my_rp_pal.utils.JwtUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Tag(name = "Authentification", description = "Inscription, connexion et gestion des tokens")
@SecurityRequirements // ← indique à Swagger que ces routes ne nécessitent pas de token
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Operation(summary = "Connexion", description = "Retourne un access token et un refresh token")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Connexion réussie"),
            @ApiResponse(responseCode = "400", description = "Mail ou mot de passe incorrect")
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getMail(), request.getPassword())
            );
            String accessToken = jwtUtils.generateToken(request.getMail());
            String refreshToken = jwtUtils.generateRefreshToken(request.getMail());
            return ResponseEntity.ok(Map.of(
                    "access_token", accessToken,
                    "refresh_token", refreshToken
            ));
        } catch (BadCredentialsException e) {
            throw new IllegalArgumentException("Mail ou mot de passe incorrect");
        }
    }

    @Operation(summary = "Rafraîchir le token", description = "Génère un nouvel access token à partir du refresh token")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Nouveau access token généré"),
            @ApiResponse(responseCode = "400", description = "Refresh token manquant ou invalide")
    })
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@Valid @RequestBody Map<String, String> body) {
        String refreshToken = body.get("refresh_token");
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new IllegalArgumentException("Refresh token manquant");
        }
        if (!jwtUtils.isTokenValid(refreshToken)) {
            throw new IllegalArgumentException("Refresh token invalide ou expiré");
        }
        String mail = jwtUtils.extractUsername(refreshToken);
        String newAccessToken = jwtUtils.generateToken(mail);
        return ResponseEntity.ok(Map.of("access_token", newAccessToken));
    }

    @Operation(summary = "Inscription", description = "Crée un nouvel utilisateur avec le rôle USER par défaut")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/register")
    public User register(@Valid @RequestBody User user) {
        if (user.getMail() == null || user.getPassword() == null) {
            throw new IllegalArgumentException("Mail et mot de passe obligatoires");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        return userService.saveUser(user);
    }
}