package com.my_rp_pal.backend_my_rp_pal.dto;

import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String pseudo;
    private String mail;
    private String role;
}