package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.GameSystemDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.GameSystemMapper;
import com.my_rp_pal.backend_my_rp_pal.model.GameSystem;
import com.my_rp_pal.backend_my_rp_pal.service.SystemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Systèmes de jeu", description = "Gestion des systèmes de jeu de rôle")
@RestController
@RequestMapping("/systems")
public class SystemController {

    @Autowired
    private SystemService systemService;

    @Autowired
    private GameSystemMapper gameSystemMapper;

    @Operation(summary = "Récupérer tous les systèmes")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des systèmes retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<GameSystemDto> getAll() {
        return gameSystemMapper.toDtoList(systemService.getSystems());
    }

    @Operation(summary = "Récupérer un système par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Système trouvé"),
            @ApiResponse(responseCode = "404", description = "Système introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public GameSystemDto getOne(@PathVariable final Long id) {
        GameSystem gameSystem = systemService.getSystem(id)
                .orElseThrow(() -> new ResourceNotFoundException("Système introuvable"));
        return gameSystemMapper.toDto(gameSystem);
    }

    @Operation(summary = "Créer un système de jeu", description = "Crée un nouveau système de jeu de rôle")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Système créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public GameSystemDto create(@Valid @RequestBody GameSystem item) {
        if (item.getName() == null || item.getName().isBlank()) {
            throw new IllegalArgumentException("Le nom du système est obligatoire");
        }
        return gameSystemMapper.toDto(systemService.saveSystem(item));
    }

    @Operation(summary = "Mettre à jour un système de jeu")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Système mis à jour"),
            @ApiResponse(responseCode = "404", description = "Système introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public GameSystemDto update(@PathVariable final Long id, @Valid @RequestBody GameSystem item) {
        GameSystem current = systemService.getSystem(id)
                .orElseThrow(() -> new ResourceNotFoundException("Système introuvable"));
        if (item.getName() != null) current.setName(item.getName());
        if (item.getDescription() != null) current.setDescription(item.getDescription());
        if (item.getVersion() != null) current.setVersion(item.getVersion());
        return gameSystemMapper.toDto(systemService.saveSystem(current));
    }

    @Operation(summary = "Supprimer un système de jeu")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Système supprimé"),
            @ApiResponse(responseCode = "404", description = "Système introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        systemService.getSystem(id)
                .orElseThrow(() -> new ResourceNotFoundException("Système introuvable"));
        systemService.deleteSystem(id);
    }
}