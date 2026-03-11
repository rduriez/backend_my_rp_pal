package com.my_rp_pal.backend_my_rp_pal.dto;

import lombok.Data;

@Data
public class SpellDto {
    private Long id;
    private GameSystemDto system;
    private String name;
    private String description;
    private String level;
    private String school;
    private String castingTime;
    private String range;
    private String duration;
}