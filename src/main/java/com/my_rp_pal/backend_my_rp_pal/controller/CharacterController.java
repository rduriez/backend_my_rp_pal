package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.CharacterDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.CharacterMapper;
import com.my_rp_pal.backend_my_rp_pal.model.Character;
import com.my_rp_pal.backend_my_rp_pal.service.CharacterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Personnages", description = "Gestion des fiches de personnage")
@RestController
@RequestMapping("/characters")
public class CharacterController {

    @Autowired
    private CharacterService characterService;

    @Autowired
    private CharacterMapper characterMapper;

    @Operation(summary = "Récupérer tous les personnages")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des personnages retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<CharacterDto> getAll() {
        return characterMapper.toDtoList(characterService.getCharacters());
    }

    @Operation(summary = "Récupérer un personnage par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Personnage trouvé"),
            @ApiResponse(responseCode = "404", description = "Personnage introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public CharacterDto getOne(@PathVariable final Long id) {
        return characterMapper.toDto(characterService.getCharacter(id)
                .orElseThrow(() -> new ResourceNotFoundException("Personnage introuvable")));
    }

    @Operation(summary = "Créer un personnage", description = "Crée une fiche de personnage liée à une campagne et un utilisateur")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Personnage créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public CharacterDto create(@Valid @RequestBody Character item) {
        if (item.getName() == null || item.getName().isBlank()) {
            throw new IllegalArgumentException("Le nom du personnage est obligatoire");
        }
        if (item.getCampaign() == null || item.getUser() == null) {
            throw new IllegalArgumentException("La campagne et l'utilisateur sont obligatoires");
        }
        return characterMapper.toDto(characterService.saveCharacter(item));
    }

    @Operation(summary = "Mettre à jour un personnage")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Personnage mis à jour"),
            @ApiResponse(responseCode = "404", description = "Personnage introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public CharacterDto update(@PathVariable final Long id, @Valid @RequestBody Character item) {
        Character current = characterService.getCharacter(id)
                .orElseThrow(() -> new ResourceNotFoundException("Personnage introuvable"));
        if (item.getName() != null) current.setName(item.getName());
        if (item.getRace() != null) current.setRace(item.getRace());
        if (item.getCharacterClass() != null) current.setCharacterClass(item.getCharacterClass());
        if (item.getLevel() != null) current.setLevel(item.getLevel());
        if (item.getStats() != null) current.setStats(item.getStats());
        return characterMapper.toDto(characterService.saveCharacter(current));
    }

    @Operation(summary = "Supprimer un personnage")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Personnage supprimé"),
            @ApiResponse(responseCode = "404", description = "Personnage introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        characterService.getCharacter(id)
                .orElseThrow(() -> new ResourceNotFoundException("Personnage introuvable"));
        characterService.deleteCharacter(id);
    }
}