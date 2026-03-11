package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.RuleDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.RuleMapper;
import com.my_rp_pal.backend_my_rp_pal.model.Rule;
import com.my_rp_pal.backend_my_rp_pal.service.RuleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Règles", description = "Gestion des règles liées aux systèmes de jeu")
@RestController
@RequestMapping("/rules")
public class RuleController {

    @Autowired
    private RuleService ruleService;

    @Autowired
    private RuleMapper ruleMapper;

    @Operation(summary = "Récupérer toutes les règles")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des règles retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<RuleDto> getAll() {
        return ruleMapper.toDtoList(ruleService.getRules());
    }

    @Operation(summary = "Récupérer une règle par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Règle trouvée"),
            @ApiResponse(responseCode = "404", description = "Règle introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public RuleDto getOne(@PathVariable final Long id) {
        return ruleMapper.toDto(ruleService.getRule(id)
                .orElseThrow(() -> new ResourceNotFoundException("Règle introuvable")));
    }

    @Operation(summary = "Créer une règle", description = "Crée une règle liée à un système de jeu")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Règle créée avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public RuleDto create(@Valid @RequestBody Rule item) {
        if (item.getTitle() == null || item.getTitle().isBlank()) {
            throw new IllegalArgumentException("Le titre de la règle est obligatoire");
        }
        if (item.getGame_system() == null) {
            throw new IllegalArgumentException("Le système est obligatoire");
        }
        return ruleMapper.toDto(ruleService.saveRule(item));
    }

    @Operation(summary = "Mettre à jour une règle")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Règle mise à jour"),
            @ApiResponse(responseCode = "404", description = "Règle introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public RuleDto update(@PathVariable final Long id, @Valid @RequestBody Rule item) {
        Rule current = ruleService.getRule(id)
                .orElseThrow(() -> new ResourceNotFoundException("Règle introuvable"));
        if (item.getTitle() != null) current.setTitle(item.getTitle());
        if (item.getContent() != null) current.setContent(item.getContent());
        if (item.getCategory() != null) current.setCategory(item.getCategory());
        return ruleMapper.toDto(ruleService.saveRule(current));
    }

    @Operation(summary = "Supprimer une règle")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Règle supprimée"),
            @ApiResponse(responseCode = "404", description = "Règle introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        ruleService.getRule(id)
                .orElseThrow(() -> new ResourceNotFoundException("Règle introuvable"));
        ruleService.deleteRule(id);
    }
}