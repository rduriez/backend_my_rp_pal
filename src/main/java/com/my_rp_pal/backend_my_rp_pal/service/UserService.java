package com.my_rp_pal.backend_my_rp_pal.service;

import java.util.Optional;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.my_rp_pal.backend_my_rp_pal.model.User;
import com.my_rp_pal.backend_my_rp_pal.repository.UserRepository;

@Data
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public Optional<User> getUser(final Long id) {
        return userRepository.findById(id);
    }

    public Iterable<User> getUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(final Long id) {
        userRepository.deleteById(id);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public Optional<User> getUserByMail(String mail) {
        return userRepository.findByMail(mail);
    }
}
