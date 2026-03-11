package com.my_rp_pal.backend_my_rp_pal.dto;

import lombok.Data;

@Data
public class CampaignDto {
    private Long id;
    private GameSystemDto system;
    private UserDto owner;
    private String name;
    private String description;
    private String status;
    private java.sql.Timestamp createdAt;
}