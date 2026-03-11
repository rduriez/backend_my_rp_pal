package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.SpellDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.SpellMapper;
import com.my_rp_pal.backend_my_rp_pal.model.Spell;
import com.my_rp_pal.backend_my_rp_pal.service.SpellService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Sorts", description = "Gestion des sorts liés aux systèmes de jeu")
@RestController
@RequestMapping("/spells")
public class SpellController {

    @Autowired
    private SpellService spellService;

    @Autowired
    private SpellMapper spellMapper;

    @Operation(summary = "Récupérer tous les sorts")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des sorts retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<SpellDto> getAll() {
        return spellMapper.toDtoList(spellService.getSpells());
    }

    @Operation(summary = "Récupérer un sort par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sort trouvé"),
            @ApiResponse(responseCode = "404", description = "Sort introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public SpellDto getOne(@PathVariable final Long id) {
        return spellMapper.toDto(spellService.getSpell(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sort introuvable")));
    }

    @Operation(summary = "Créer un sort", description = "Crée un sort lié à un système de jeu")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sort créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public SpellDto create(@Valid @RequestBody Spell item) {
        if (item.getName() == null || item.getName().isBlank()) {
            throw new IllegalArgumentException("Le nom du sort est obligatoire");
        }
        if (item.getGame_system() == null) {
            throw new IllegalArgumentException("Le système est obligatoire");
        }
        return spellMapper.toDto(spellService.saveSpell(item));
    }

    @Operation(summary = "Mettre à jour un sort")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sort mis à jour"),
            @ApiResponse(responseCode = "404", description = "Sort introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public SpellDto update(@PathVariable final Long id, @Valid @RequestBody Spell item) {
        Spell current = spellService.getSpell(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sort introuvable"));
        if (item.getName() != null) current.setName(item.getName());
        if (item.getDescription() != null) current.setDescription(item.getDescription());
        if (item.getLevel() != null) current.setLevel(item.getLevel());
        if (item.getSchool() != null) current.setSchool(item.getSchool());
        if (item.getCastingTime() != null) current.setCastingTime(item.getCastingTime());
        if (item.getRange() != null) current.setRange(item.getRange());
        if (item.getDuration() != null) current.setDuration(item.getDuration());
        return spellMapper.toDto(spellService.saveSpell(current));
    }

    @Operation(summary = "Supprimer un sort")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sort supprimé"),
            @ApiResponse(responseCode = "404", description = "Sort introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        spellService.getSpell(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sort introuvable"));
        spellService.deleteSpell(id);
    }
}