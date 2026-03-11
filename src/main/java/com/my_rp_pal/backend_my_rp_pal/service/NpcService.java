package com.my_rp_pal.backend_my_rp_pal.service;

import com.my_rp_pal.backend_my_rp_pal.model.Npc;
import com.my_rp_pal.backend_my_rp_pal.repository.NpcRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class NpcService {

    @Autowired
    private NpcRepository npcRepository;

    public Iterable<Npc> getNpcs() {
        return npcRepository.findAll();
    }

    public Optional<Npc> getNpc(final Long id) {
        return npcRepository.findById(id);
    }

    public Npc saveNpc(Npc item) {
        return npcRepository.save(item);
    }

    public void deleteNpc(final Long id) {
        npcRepository.deleteById(id);
    }
}