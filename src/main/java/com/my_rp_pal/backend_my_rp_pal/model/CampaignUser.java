package com.my_rp_pal.backend_my_rp_pal.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "campaign_users")
public class CampaignUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "campaign_id", nullable = false)
    private Campaign campaign;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String role = "player";
}