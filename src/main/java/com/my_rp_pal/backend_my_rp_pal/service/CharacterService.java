package com.my_rp_pal.backend_my_rp_pal.service;

import com.my_rp_pal.backend_my_rp_pal.model.Character;
import com.my_rp_pal.backend_my_rp_pal.repository.CharacterRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class CharacterService {

    @Autowired
    private CharacterRepository characterRepository;

    public Iterable<Character> getCharacters() {
        return characterRepository.findAll();
    }

    public Optional<Character> getCharacter(final Long id) {
        return characterRepository.findById(id);
    }

    public Character saveCharacter(Character item) {
        return characterRepository.save(item);
    }

    public void deleteCharacter(final Long id) {
        characterRepository.deleteById(id);
    }
}