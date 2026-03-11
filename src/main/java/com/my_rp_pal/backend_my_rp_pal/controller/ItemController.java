package com.my_rp_pal.backend_my_rp_pal.controller;

import com.my_rp_pal.backend_my_rp_pal.dto.ItemDto;
import com.my_rp_pal.backend_my_rp_pal.exception.ResourceNotFoundException;
import com.my_rp_pal.backend_my_rp_pal.mapper.ItemMapper;
import com.my_rp_pal.backend_my_rp_pal.model.Item;
import com.my_rp_pal.backend_my_rp_pal.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Objets", description = "Gestion des objets liés aux systèmes de jeu")
@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @Autowired
    private ItemMapper itemMapper;

    @Operation(summary = "Récupérer tous les objets")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des objets retournée"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping
    public Iterable<ItemDto> getAll() {
        return itemMapper.toDtoList(itemService.getItems());
    }

    @Operation(summary = "Récupérer un objet par id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Objet trouvé"),
            @ApiResponse(responseCode = "404", description = "Objet introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/{id}")
    public ItemDto getOne(@PathVariable final Long id) {
        return itemMapper.toDto(itemService.getItem(id)
                .orElseThrow(() -> new ResourceNotFoundException("Objet introuvable")));
    }

    @Operation(summary = "Créer un objet", description = "Crée un objet lié à un système de jeu")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Objet créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PostMapping
    public ItemDto create(@Valid @RequestBody Item item) {
        if (item.getName() == null || item.getName().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'objet est obligatoire");
        }
        if (item.getGame_system() == null) {
            throw new IllegalArgumentException("Le système est obligatoire");
        }
        return itemMapper.toDto(itemService.saveItem(item));
    }

    @Operation(summary = "Mettre à jour un objet")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Objet mis à jour"),
            @ApiResponse(responseCode = "404", description = "Objet introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @PutMapping("/{id}")
    public ItemDto update(@PathVariable final Long id, @Valid @RequestBody Item item) {
        Item current = itemService.getItem(id)
                .orElseThrow(() -> new ResourceNotFoundException("Objet introuvable"));
        if (item.getName() != null) current.setName(item.getName());
        if (item.getDescription() != null) current.setDescription(item.getDescription());
        if (item.getType() != null) current.setType(item.getType());
        if (item.getRarity() != null) current.setRarity(item.getRarity());
        return itemMapper.toDto(itemService.saveItem(current));
    }

    @Operation(summary = "Supprimer un objet")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Objet supprimé"),
            @ApiResponse(responseCode = "404", description = "Objet introuvable"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        itemService.getItem(id)
                .orElseThrow(() -> new ResourceNotFoundException("Objet introuvable"));
        itemService.deleteItem(id);
    }
}