package com.my_rp_pal.backend_my_rp_pal.dto;

import lombok.Data;

@Data
public class MonsterDto {
    private Long id;
    private GameSystemDto system;
    private String name;
    private String description;
    private Integer hitPoints;
    private Integer armorClass;
    private String challengeRating;
}