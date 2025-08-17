 package com.clarityhub.backend.service;

import com.clarityhub.backend.entity.User;
import com.clarityhub.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);  
    }

    public User register(User user) {
        return userRepository.save(user);
    }
}
