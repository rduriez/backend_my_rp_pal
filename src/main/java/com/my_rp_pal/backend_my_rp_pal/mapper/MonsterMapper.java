package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.MonsterDto;
import com.my_rp_pal.backend_my_rp_pal.model.Monster;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class MonsterMapper {
    @Autowired
    private GameSystemMapper gameSystemMapper;
    public MonsterDto toDto(Monster item) {
        MonsterDto dto = new MonsterDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setHitPoints(item.getHitPoints());
        dto.setArmorClass(item.getArmorClass());
        dto.setChallengeRating(item.getChallengeRating());
        if (item.getGame_system() != null) dto.setSystem(gameSystemMapper.toDto(item.getGame_system()));
        return dto;
    }

    public List<MonsterDto> toDtoList(Iterable<Monster> items) {
        List<MonsterDto> dtos = new ArrayList<>();
        items.forEach(item -> dtos.add(toDto(item)));
        return dtos;
    }
}