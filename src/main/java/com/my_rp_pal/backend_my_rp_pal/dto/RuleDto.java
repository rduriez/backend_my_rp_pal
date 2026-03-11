package com.my_rp_pal.backend_my_rp_pal.dto;

import lombok.Data;

@Data
public class RuleDto {
    private Long id;
    private GameSystemDto system;
    private String title;
    private String content;
    private String category;
}