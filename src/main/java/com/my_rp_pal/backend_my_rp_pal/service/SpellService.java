package com.my_rp_pal.backend_my_rp_pal.service;

import com.my_rp_pal.backend_my_rp_pal.model.Spell;
import com.my_rp_pal.backend_my_rp_pal.repository.SpellRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class SpellService {

    @Autowired
    private SpellRepository spellRepository;

    public Iterable<Spell> getSpells() {
        return spellRepository.findAll();
    }

    public Optional<Spell> getSpell(final Long id) {
        return spellRepository.findById(id);
    }

    public Spell saveSpell(Spell item) {
        return spellRepository.save(item);
    }

    public void deleteSpell(final Long id) {
        spellRepository.deleteById(id);
    }
}