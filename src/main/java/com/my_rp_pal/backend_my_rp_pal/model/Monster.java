package com.my_rp_pal.backend_my_rp_pal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name = "monsters")
public class Monster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "system_id", nullable = false)
    private GameSystem game_system;

    @NotBlank(message = "Le nom est obligatoire")
    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "hit_points")
    @NotBlank(message = "Les points de vie est obligatoire")
    private Integer hitPoints;

    @Column(name = "armor_class")
    @NotBlank(message = "La classe d'armure est obligatoire")
    private Integer armorClass;

    @Column(name = "challenge_rating")
    private String challengeRating;
}