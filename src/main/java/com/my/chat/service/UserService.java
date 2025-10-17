package com.my.chat.service;

import com.my.chat.entity.User;
import com.my.chat.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public Optional<User> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> u.getPassword().equals(password));
    }

    public String getNicknameByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(u -> u.getNickname())
                .orElse("Unknown");
    }
}
