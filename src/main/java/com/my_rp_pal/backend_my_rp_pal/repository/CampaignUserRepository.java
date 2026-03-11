package com.my_rp_pal.backend_my_rp_pal.repository;

import com.my_rp_pal.backend_my_rp_pal.model.CampaignUser;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignUserRepository extends CrudRepository<CampaignUser, Long> {

    Iterable<CampaignUser> findByCampaignId(Long campaignId);

    Iterable<CampaignUser> findByUserId(Long userId);
}