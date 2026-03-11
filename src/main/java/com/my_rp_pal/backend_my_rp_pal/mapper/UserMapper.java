package com.my_rp_pal.backend_my_rp_pal.mapper;

import com.my_rp_pal.backend_my_rp_pal.dto.UserDto;
import com.my_rp_pal.backend_my_rp_pal.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDto toDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setPseudo(user.getPseudo());
        dto.setMail(user.getMail());
        dto.setRole(user.getRole());
        return dto;
    }

    public Iterable<UserDto> toDtoList(Iterable<User> users) {
        java.util.List<UserDto> dtos = new java.util.ArrayList<>();
        users.forEach(user -> dtos.add(toDto(user)));
        return dtos;
    }
}