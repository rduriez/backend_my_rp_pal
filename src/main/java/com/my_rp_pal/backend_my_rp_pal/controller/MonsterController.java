package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.MonsterDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.MonsterMapper;
import com.my_rp_pal.backend_my_rp_pal.model.Monster;
import com.my_rp_pal.backend_my_rp_pal.service.MonsterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Monstres", description = "Gestion des monstres liés aux systèmes de jeu")
@RestController
@RequestMapping("/monsters")
public class MonsterController {

    @Autowired
    private MonsterService monsterService;

    @Autowired
    private MonsterMapper monsterMapper;

    @Operation(summary = "Récupérer tous les monstres")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des monstres retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<MonsterDto> getAll() {
        return monsterMapper.toDtoList(monsterService.getMonsters());
    }

    @Operation(summary = "Récupérer un monstre par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Monstre trouvé"),
            @ApiResponse(responseCode = "404", description = "Monstre introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public MonsterDto getOne(@PathVariable final Long id) {
        return monsterMapper.toDto(monsterService.getMonster(id)
                .orElseThrow(() -> new ResourceNotFoundException("Monstre introuvable")));
    }

    @Operation(summary = "Créer un monstre", description = "Crée un monstre lié à un système de jeu")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Monstre créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public MonsterDto create(@Valid @RequestBody Monster item) {
        if (item.getName() == null || item.getName().isBlank()) {
            throw new IllegalArgumentException("Le nom du monstre est obligatoire");
        }
        if (item.getGame_system() == null) {
            throw new IllegalArgumentException("Le système est obligatoire");
        }
        return monsterMapper.toDto(monsterService.saveMonster(item));
    }

    @Operation(summary = "Mettre à jour un monstre")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Monstre mis à jour"),
            @ApiResponse(responseCode = "404", description = "Monstre introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public MonsterDto update(@PathVariable final Long id, @Valid @RequestBody Monster item) {
        Monster current = monsterService.getMonster(id)
                .orElseThrow(() -> new ResourceNotFoundException("Monstre introuvable"));
        if (item.getName() != null) current.setName(item.getName());
        if (item.getDescription() != null) current.setDescription(item.getDescription());
        if (item.getHitPoints() != null) current.setHitPoints(item.getHitPoints());
        if (item.getArmorClass() != null) current.setArmorClass(item.getArmorClass());
        if (item.getChallengeRating() != null) current.setChallengeRating(item.getChallengeRating());
        return monsterMapper.toDto(monsterService.saveMonster(current));
    }

    @Operation(summary = "Supprimer un monstre")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Monstre supprimé"),
            @ApiResponse(responseCode = "404", description = "Monstre introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        monsterService.getMonster(id)
                .orElseThrow(() -> new ResourceNotFoundException("Monstre introuvable"));
        monsterService.deleteMonster(id);
    }
}