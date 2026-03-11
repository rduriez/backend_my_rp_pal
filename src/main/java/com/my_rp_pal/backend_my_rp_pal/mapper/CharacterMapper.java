package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.CharacterDto;
import com.my_rp_pal.backend_my_rp_pal.model.Character;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class CharacterMapper {
    @Autowired
    private CampaignMapper campaignMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private GameSystemMapper gameSystemMapper;
    public CharacterDto toDto(Character item) {
        CharacterDto dto = new CharacterDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setRace(item.getRace());
        dto.setCharacterClass(item.getCharacterClass());
        dto.setLevel(item.getLevel());
        dto.setStats(item.getStats());
        dto.setCreatedAt(item.getCreatedAt());
        if (item.getCampaign() != null) dto.setCampaign(campaignMapper.toDto(item.getCampaign()));
        if (item.getUser() != null) dto.setUser(userMapper.toDto(item.getUser()));
        if (item.getGame_system() != null) dto.setSystem(gameSystemMapper.toDto(item.getGame_system()));
        return dto;
    }

    public List<CharacterDto> toDtoList(Iterable<Character> items) {
        List<CharacterDto> dtos = new ArrayList<>();
        items.forEach(item -> dtos.add(toDto(item)));
        return dtos;
    }
}