package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.CampaignDto;
import com.my_rp_pal.backend_my_rp_pal.model.Campaign;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class CampaignMapper {
    @Autowired
    private GameSystemMapper gameSystemMapper;
    @Autowired
    private UserMapper userMapper;
    public CampaignDto toDto(Campaign item) {
        CampaignDto dto = new CampaignDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setStatus(item.getStatus());
        dto.setCreatedAt(item.getCreatedAt());
        if (item.getGame_system() != null) dto.setSystem(gameSystemMapper.toDto(item.getGame_system()));
        if (item.getOwner() != null) dto.setOwner(userMapper.toDto(item.getOwner()));
        return dto;
    }

    public List<CampaignDto> toDtoList(Iterable<Campaign> items) {
        List<CampaignDto> dtos = new ArrayList<>();
        items.forEach(item -> dtos.add(toDto(item)));
        return dtos;
    }
}