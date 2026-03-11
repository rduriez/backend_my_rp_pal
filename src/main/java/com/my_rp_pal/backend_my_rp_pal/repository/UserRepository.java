package com.my_rp_pal.backend_my_rp_pal.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.my_rp_pal.backend_my_rp_pal.model.User;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByMail(String mail);
}

