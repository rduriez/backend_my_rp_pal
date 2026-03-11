package com.my_rp_pal.backend_my_rp_pal.dto;

import lombok.Data;

@Data
public class CharacterDto {
    private Long id;
    private CampaignDto campaign;
    private UserDto user;
    private GameSystemDto system;
    private String name;
    private String race;
    private String characterClass;
    private Integer level;
    private String stats;
    private java.sql.Timestamp createdAt;
}