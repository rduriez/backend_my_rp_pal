package com.my_rp_pal.backend_my_rp_pal.service;

import com.my_rp_pal.backend_my_rp_pal.model.GameSystem;
import com.my_rp_pal.backend_my_rp_pal.repository.SystemRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class SystemService {

    @Autowired
    private SystemRepository systemRepository;

    public Iterable<GameSystem> getSystems() {
        return systemRepository.findAll();
    }

    public Optional<GameSystem> getSystem(final Long id) {
        return systemRepository.findById(id);
    }

    public GameSystem saveSystem(GameSystem item) {
        return systemRepository.save(item);
    }

    public void deleteSystem(final Long id) {
        systemRepository.deleteById(id);
    }
}