package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.RuleDto;
import com.my_rp_pal.backend_my_rp_pal.model.Rule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class RuleMapper {
    @Autowired
    private GameSystemMapper gameSystemMapper;
    public RuleDto toDto(Rule item) {
        RuleDto dto = new RuleDto();
        dto.setId(item.getId());
        dto.setTitle(item.getTitle());
        dto.setContent(item.getContent());
        dto.setCategory(item.getCategory());
        if (item.getGame_system() != null) dto.setSystem(gameSystemMapper.toDto(item.getGame_system()));
        return dto;
    }

    public List<RuleDto> toDtoList(Iterable<Rule> items) {
        List<RuleDto> dtos = new ArrayList<>();
        items.forEach(item -> dtos.add(toDto(item)));
        return dtos;
    }
}