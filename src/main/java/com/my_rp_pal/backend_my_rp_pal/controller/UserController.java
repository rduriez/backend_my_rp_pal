package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.UserDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.UserMapper;
import com.my_rp_pal.backend_my_rp_pal.model.User;
import com.my_rp_pal.backend_my_rp_pal.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Tag(name = "Utilisateurs", description = "Gestion des utilisateurs")
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;

    @Operation(summary = "Récupérer tous les utilisateurs")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des utilisateurs retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<UserDto> getUsers() {
        return userMapper.toDtoList(userService.getUsers());
    }

    @Operation(summary = "Récupérer un utilisateur par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur trouvé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable final Long id) {
        return userMapper.toDto(userService.getUser(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable")));
    }

    @Operation(summary = "Créer un utilisateur")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public UserDto createUser(@Valid @RequestBody User user) {
        if (user.getMail() == null || user.getMail().isBlank()) {
            throw new IllegalArgumentException("Le mail est obligatoire");
        }
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new IllegalArgumentException("Le mot de passe est obligatoire");
        }
        return userMapper.toDto(userService.saveUser(user));
    }

    @Operation(summary = "Mettre à jour un utilisateur")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur mis à jour"),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public UserDto updateUser(@PathVariable final Long id, @Valid @RequestBody User user) {
        User currentUser = userService.getUser(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));
        if (user.getFirstName() != null) currentUser.setFirstName(user.getFirstName());
        if (user.getLastName() != null) currentUser.setLastName(user.getLastName());
        if (user.getPseudo() != null) currentUser.setPseudo(user.getPseudo());
        if (user.getMail() != null) currentUser.setMail(user.getMail());
        if (user.getPassword() != null) currentUser.setPassword(user.getPassword());
        if (user.getRole() != null) currentUser.setRole(user.getRole());
        return userMapper.toDto(userService.saveUser(currentUser));
    }

    @Operation(summary = "Supprimer un utilisateur")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur supprimé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable final Long id) {
        userService.getUser(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));
        userService.deleteUser(id);
    }

    @Operation(summary = "Récupérer l'utilisateur connecté")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur connecté retourné"),
            @ApiResponse(responseCode = "401", description = "Non authentifié"),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable")
    })
    @GetMapping("/me")
    public UserDto getMe(@AuthenticationPrincipal UserDetails userDetails) {
        return userMapper.toDto(
                userService.getUserByMail(userDetails.getUsername())
                        .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"))
        );
    }
}