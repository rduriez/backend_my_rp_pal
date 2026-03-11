package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.CampaignDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.CampaignMapper;
import com.my_rp_pal.backend_my_rp_pal.model.Campaign;
import com.my_rp_pal.backend_my_rp_pal.service.CampaignService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Campagnes", description = "Gestion des campagnes de jeu de rôle")
@RestController
@RequestMapping("/campaigns")
public class CampaignController {

    @Autowired
    private CampaignService campaignService;

    @Autowired
    private CampaignMapper campaignMapper;

    @Operation(summary = "Récupérer toutes les campagnes")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des campagnes retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<CampaignDto> getAll() {
        return campaignMapper.toDtoList(campaignService.getCampaigns());
    }

    @Operation(summary = "Récupérer une campagne par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Campagne trouvée"),
            @ApiResponse(responseCode = "404", description = "Campagne introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public CampaignDto getOne(@PathVariable final Long id) {
        return campaignMapper.toDto(campaignService.getCampaign(id)
                .orElseThrow(() -> new ResourceNotFoundException("Campagne introuvable")));
    }

    @Operation(summary = "Créer une campagne")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Campagne créée avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public CampaignDto create(@Valid @RequestBody Campaign item) {
        if (item.getName() == null || item.getName().isBlank()) {
            throw new IllegalArgumentException("Le nom de la campagne est obligatoire");
        }
        return campaignMapper.toDto(campaignService.saveCampaign(item));
    }

    @Operation(summary = "Mettre à jour une campagne")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Campagne mise à jour"),
            @ApiResponse(responseCode = "404", description = "Campagne introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public CampaignDto update(@PathVariable final Long id, @Valid @RequestBody Campaign item) {
        Campaign current = campaignService.getCampaign(id)
                .orElseThrow(() -> new ResourceNotFoundException("Campagne introuvable"));
        if (item.getName() != null) current.setName(item.getName());
        if (item.getDescription() != null) current.setDescription(item.getDescription());
        if (item.getStatus() != null) current.setStatus(item.getStatus());
        return campaignMapper.toDto(campaignService.saveCampaign(current));
    }

    @Operation(summary = "Supprimer une campagne")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Campagne supprimée"),
            @ApiResponse(responseCode = "404", description = "Campagne introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        campaignService.getCampaign(id)
                .orElseThrow(() -> new ResourceNotFoundException("Campagne introuvable"));
        campaignService.deleteCampaign(id);
    }
}