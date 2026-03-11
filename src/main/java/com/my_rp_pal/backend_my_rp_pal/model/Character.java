package com.my_rp_pal.backend_my_rp_pal.model;

import jakarta.persistence.*;
import lombok.Data;
import java.sql.Timestamp;

@Data
@Entity
@Table(name = "characters")
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "campaign_id", nullable = false)
    private Campaign campaign;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "system_id", nullable = false)
    private GameSystem game_system;

    @Column(nullable = false)
    private String name;

    @Column
    private String race;

    @Column(name = "class")
    private String characterClass;

    @Column(nullable = false)
    private Integer level = 1;

    @Column(columnDefinition = "JSON")
    private String stats;

    @Column(name = "created_at")
    private Timestamp createdAt;
}