package com.my_rp_pal.backend_my_rp_pal.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String mail;
    private String password;
}
