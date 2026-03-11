package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.GameSystemDto;
import com.my_rp_pal.backend_my_rp_pal.model.GameSystem;

import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class GameSystemMapper {

    public GameSystemDto toDto(GameSystem item) {
        GameSystemDto dto = new GameSystemDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setVersion(item.getVersion());

        return dto;
    }

    public List<GameSystemDto> toDtoList(Iterable<GameSystem> items) {
        List<GameSystemDto> dtos = new ArrayList<>();
        items.forEach(item -> dtos.add(toDto(item)));
        return dtos;
    }
}