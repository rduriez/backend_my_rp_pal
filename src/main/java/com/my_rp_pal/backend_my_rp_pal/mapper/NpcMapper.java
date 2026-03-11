package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.NpcDto;
import com.my_rp_pal.backend_my_rp_pal.model.Npc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class NpcMapper {
    @Autowired
    private GameSystemMapper gameSystemMapper;
    public NpcDto toDto(Npc item) {
        NpcDto dto = new NpcDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setRole(item.getRole());
        if (item.getGame_system() != null) dto.setSystem(gameSystemMapper.toDto(item.getGame_system()));
        return dto;
    }

    public List<NpcDto> toDtoList(Iterable<Npc> items) {
        List<NpcDto> dtos = new ArrayList<>();
        items.forEach(item -> dtos.add(toDto(item)));
        return dtos;
    }
}