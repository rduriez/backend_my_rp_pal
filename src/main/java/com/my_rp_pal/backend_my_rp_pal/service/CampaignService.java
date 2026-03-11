package com.my_rp_pal.backend_my_rp_pal.service;

import com.my_rp_pal.backend_my_rp_pal.model.Campaign;
import com.my_rp_pal.backend_my_rp_pal.repository.CampaignRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class CampaignService {

    @Autowired
    private CampaignRepository campaignRepository;

    public Iterable<Campaign> getCampaigns() {
        return campaignRepository.findAll();
    }

    public Optional<Campaign> getCampaign(final Long id) {
        return campaignRepository.findById(id);
    }

    public Campaign saveCampaign(Campaign item) {
        return campaignRepository.save(item);
    }

    public void deleteCampaign(final Long id) {
        campaignRepository.deleteById(id);
    }
}