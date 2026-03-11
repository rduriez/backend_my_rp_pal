package com.my_rp_pal.backend_my_rp_pal.repository;

import com.my_rp_pal.backend_my_rp_pal.model.Npc;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NpcRepository extends CrudRepository<Npc, Long> {
}