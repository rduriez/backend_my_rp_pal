package com.my_rp_pal.backend_my_rp_pal.dto;

import lombok.Data;

@Data
public class CampaignUserDto {
    private Long id;
    private CampaignDto campaign;
    private UserDto user;
    private String role;
}