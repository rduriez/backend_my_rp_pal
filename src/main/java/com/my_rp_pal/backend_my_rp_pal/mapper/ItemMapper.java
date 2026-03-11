package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.ItemDto;
import com.my_rp_pal.backend_my_rp_pal.model.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class ItemMapper {
    @Autowired
    private GameSystemMapper gameSystemMapper;
    public ItemDto toDto(Item item) {
        ItemDto dto = new ItemDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setType(item.getType());
        dto.setRarity(item.getRarity());
        if (item.getGame_system() != null) dto.setSystem(gameSystemMapper.toDto(item.getGame_system()));
        return dto;
    }

    public List<ItemDto> toDtoList(Iterable<Item> items) {
        List<ItemDto> dtos = new ArrayList<>();
        items.forEach(item -> dtos.add(toDto(item)));
        return dtos;
    }
}