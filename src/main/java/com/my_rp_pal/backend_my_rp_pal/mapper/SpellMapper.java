package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.SpellDto;
import com.my_rp_pal.backend_my_rp_pal.model.Spell;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class SpellMapper {
    @Autowired
    private GameSystemMapper gameSystemMapper;
    public SpellDto toDto(Spell item) {
        SpellDto dto = new SpellDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setLevel(item.getLevel());
        dto.setSchool(item.getSchool());
        dto.setCastingTime(item.getCastingTime());
        dto.setRange(item.getRange());
        dto.setDuration(item.getDuration());
        if (item.getGame_system() != null) dto.setSystem(gameSystemMapper.toDto(item.getGame_system()));
        return dto;
    }

    public List<SpellDto> toDtoList(Iterable<Spell> items) {
        List<SpellDto> dtos = new ArrayList<>();
        items.forEach(item -> dtos.add(toDto(item)));
        return dtos;
    }
}