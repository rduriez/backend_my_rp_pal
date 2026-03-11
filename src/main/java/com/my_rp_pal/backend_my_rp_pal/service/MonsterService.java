package com.my_rp_pal.backend_my_rp_pal.service;

import com.my_rp_pal.backend_my_rp_pal.model.Monster;
import com.my_rp_pal.backend_my_rp_pal.repository.MonsterRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class MonsterService {

    @Autowired
    private MonsterRepository monsterRepository;

    public Iterable<Monster> getMonsters() {
        return monsterRepository.findAll();
    }

    public Optional<Monster> getMonster(final Long id) {
        return monsterRepository.findById(id);
    }

    public Monster saveMonster(Monster item) {
        return monsterRepository.save(item);
    }

    public void deleteMonster(final Long id) {
        monsterRepository.deleteById(id);
    }
}