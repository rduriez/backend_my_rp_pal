package com.my_rp_pal.backend_my_rp_pal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "spells")
public class Spell {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du sort est obligatoire")
    private String name;

    @NotNull(message = "Le système est obligatoire")
    @ManyToOne
    @JoinColumn(name = "system_id", nullable = false)
    private GameSystem game_system;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column
    @NotBlank(message = "Le niveau est obligatoire")
    private String level;

    @Column
    private String school;

    @Column(name = "casting_time")
    private String castingTime;

    @Column
    @NotBlank(message = "La portée est obligatoire")
    private String range;

    @Column
    @NotBlank(message = "La durée est obligatoire")
    private String duration;
}