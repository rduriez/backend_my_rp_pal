package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.NpcDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.NpcMapper;
import com.my_rp_pal.backend_my_rp_pal.model.Npc;
import com.my_rp_pal.backend_my_rp_pal.service.NpcService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "PNJ", description = "Gestion des personnages non joueurs liés aux systèmes de jeu")
@RestController
@RequestMapping("/npcs")
public class NpcController {

    @Autowired
    private NpcService npcService;

    @Autowired
    private NpcMapper npcMapper;

    @Operation(summary = "Récupérer tous les PNJ")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des PNJ retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<NpcDto> getAll() {
        return npcMapper.toDtoList(npcService.getNpcs());
    }

    @Operation(summary = "Récupérer un PNJ par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "PNJ trouvé"),
            @ApiResponse(responseCode = "404", description = "PNJ introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public NpcDto getOne(@PathVariable final Long id) {
        return npcMapper.toDto(npcService.getNpc(id)
                .orElseThrow(() -> new ResourceNotFoundException("PNJ introuvable")));
    }

    @Operation(summary = "Créer un PNJ", description = "Crée un personnage non joueur lié à un système de jeu")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "PNJ créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public NpcDto create(@Valid @RequestBody Npc item) {
        if (item.getName() == null || item.getName().isBlank()) {
            throw new IllegalArgumentException("Le nom du PNJ est obligatoire");
        }
        if (item.getGame_system() == null) {
            throw new IllegalArgumentException("Le système est obligatoire");
        }
        return npcMapper.toDto(npcService.saveNpc(item));
    }

    @Operation(summary = "Mettre à jour un PNJ")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "PNJ mis à jour"),
            @ApiResponse(responseCode = "404", description = "PNJ introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public NpcDto update(@PathVariable final Long id, @Valid @RequestBody Npc item) {
        Npc current = npcService.getNpc(id)
                .orElseThrow(() -> new ResourceNotFoundException("PNJ introuvable"));
        if (item.getName() != null) current.setName(item.getName());
        if (item.getDescription() != null) current.setDescription(item.getDescription());
        if (item.getRole() != null) current.setRole(item.getRole());
        return npcMapper.toDto(npcService.saveNpc(current));
    }

    @Operation(summary = "Supprimer un PNJ")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "PNJ supprimé"),
            @ApiResponse(responseCode = "404", description = "PNJ introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        npcService.getNpc(id)
                .orElseThrow(() -> new ResourceNotFoundException("PNJ introuvable"));
        npcService.deleteNpc(id);
    }
}