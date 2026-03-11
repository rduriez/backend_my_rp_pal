package com.my_rp_pal.backend_my_rp_pal.service;

import com.my_rp_pal.backend_my_rp_pal.model.CampaignUser;
import com.my_rp_pal.backend_my_rp_pal.repository.CampaignUserRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class CampaignUserService {

    @Autowired
    private CampaignUserRepository campaignUserRepository;

    public Iterable<CampaignUser> getCampaignUsers() {
        return campaignUserRepository.findAll();
    }

    public Optional<CampaignUser> getCampaignUser(final Long id) {
        return campaignUserRepository.findById(id);
    }

    public Iterable<CampaignUser> getCampaignUsersByCampaign(final Long campaignId) {
        return campaignUserRepository.findByCampaignId(campaignId);
    }

    public Iterable<CampaignUser> getCampaignUsersByUser(final Long userId) {
        return campaignUserRepository.findByUserId(userId);
    }

    public CampaignUser saveCampaignUser(CampaignUser item) {
        return campaignUserRepository.save(item);
    }

    public void deleteCampaignUser(final Long id) {
        campaignUserRepository.deleteById(id);
    }
}