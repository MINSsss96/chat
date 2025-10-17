package com.my.chat.service;

import com.my.chat.dto.ChatMessageDto;
import com.my.chat.dto.ChatUserDto;
import com.my.chat.entity.ChatMessage;
import com.my.chat.entity.User;
import com.my.chat.repository.ChatMessageRepository;
import com.my.chat.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatService {
    private final UserRepository userRepo;
    private final ChatMessageRepository msgRepo;

    @Transactional
    public void connectUser(String username, String sessionId) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        user.setOnline(true);
        user.setSessionId(sessionId);
        user.setConnectedAt(LocalDateTime.now());
        userRepo.save(user);
    }

    @Transactional
    public void disconnectUser(String sessionId) {
        userRepo.findBySessionId(sessionId).ifPresent(user -> {
            user.setOnline(false);
            user.setSessionId(null);
            user.setDisconnectedAt(LocalDateTime.now());
            userRepo.save(user);
        });
    }

    @Transactional
    public void addMessage(ChatMessageDto dto) {
        ChatMessage msg = new ChatMessage();
        msg.setSender(dto.getSender());
        msg.setContent(dto.getContent());
        msg.setCreatedAt(LocalDateTime.now());
        msgRepo.save(msg);
    }

    @Transactional(readOnly = true)
    public List<ChatMessage> getRecentMessages() {
        return msgRepo.findTop30ByOrderByCreatedAtDesc()
                .stream()
                .sorted((a, b) -> a.getCreatedAt().compareTo(b.getCreatedAt()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ChatUserDto> getOnlineUsers() {
        return userRepo.findByOnlineTrue().stream()
                .map(u -> new ChatUserDto(u.getUsername(), u.getNickname()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public String getNicknameByUsername(String username) {
        return userRepo.findByUsername(username)
                .map(User::getNickname)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }
}

