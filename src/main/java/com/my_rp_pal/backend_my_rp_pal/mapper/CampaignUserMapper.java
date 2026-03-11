package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.CampaignUserDto;
import com.my_rp_pal.backend_my_rp_pal.model.CampaignUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class CampaignUserMapper {
    @Autowired
    private CampaignMapper campaignMapper;

    @Autowired
    private UserMapper userMapper;

    public CampaignUserDto toDto(CampaignUser item) {
        CampaignUserDto dto = new CampaignUserDto();
        dto.setId(item.getId());
        dto.setRole(item.getRole());
        if (item.getCampaign() != null) dto.setCampaign(campaignMapper.toDto(item.getCampaign()));
        if (item.getUser() != null) dto.setUser(userMapper.toDto(item.getUser()));
        return dto;
    }

    public List<CampaignUserDto> toDtoList(Iterable<CampaignUser> items) {
        List<CampaignUserDto> dtos = new ArrayList<>();
        items.forEach(item -> dtos.add(toDto(item)));
        return dtos;
    }
}