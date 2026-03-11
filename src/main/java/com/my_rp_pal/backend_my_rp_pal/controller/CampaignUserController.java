package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.CampaignUserDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.CampaignUserMapper;
import com.my_rp_pal.backend_my_rp_pal.model.CampaignUser;
import com.my_rp_pal.backend_my_rp_pal.service.CampaignUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Membres de campagne", description = "Gestion des membres associés aux campagnes")
@RestController
@RequestMapping("/campaign-users")
public class CampaignUserController {

    @Autowired
    private CampaignUserService campaignUserService;

    @Autowired
    private CampaignUserMapper campaignUserMapper;

    @Operation(summary = "Récupérer tous les membres")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des membres retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<CampaignUserDto> getAll() {
        return campaignUserMapper.toDtoList(campaignUserService.getCampaignUsers());
    }

    @Operation(summary = "Récupérer un membre par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membre trouvé"),
            @ApiResponse(responseCode = "404", description = "Membre introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public CampaignUserDto getOne(@PathVariable final Long id) {
        return campaignUserMapper.toDto(campaignUserService.getCampaignUser(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable")));
    }

    @Operation(summary = "Récupérer tous les membres d'une campagne")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des membres de la campagne retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/campaign/{campaignId}")
    public Iterable<CampaignUser> getByCampaign(@PathVariable final Long campaignId) {
        return campaignUserService.getCampaignUsersByCampaign(campaignId);
    }

    @Operation(summary = "Récupérer toutes les campagnes d'un utilisateur")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des campagnes de l'utilisateur retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/user/{userId}")
    public Iterable<CampaignUser> getByUser(@PathVariable final Long userId) {
        return campaignUserService.getCampaignUsersByUser(userId);
    }

    @Operation(summary = "Ajouter un membre à une campagne")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membre ajouté avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public CampaignUserDto create(@Valid @RequestBody CampaignUser item) {
        if (item.getCampaign() == null || item.getUser() == null) {
            throw new IllegalArgumentException("La campagne et l'utilisateur sont obligatoires");
        }
        return campaignUserMapper.toDto(campaignUserService.saveCampaignUser(item));
    }

    @Operation(summary = "Mettre à jour le rôle d'un membre")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membre mis à jour"),
            @ApiResponse(responseCode = "404", description = "Membre introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public CampaignUserDto update(@PathVariable final Long id, @Valid @RequestBody CampaignUser item) {
        CampaignUser current = campaignUserService.getCampaignUser(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable"));
        if (item.getRole() != null) current.setRole(item.getRole());
        return campaignUserMapper.toDto(campaignUserService.saveCampaignUser(current));
    }

    @Operation(summary = "Retirer un membre d'une campagne")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membre retiré"),
            @ApiResponse(responseCode = "404", description = "Membre introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        campaignUserService.getCampaignUser(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable"));
        campaignUserService.deleteCampaignUser(id);
    }
}