package com.my_rp_pal.backend_my_rp_pal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name = "npcs")
public class Npc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "system_id", nullable = false)
    private GameSystem game_system;

    @Column(nullable = false)
    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column
    private String role;
}