package com.my.chat.controller;

import com.my.chat.config.StompPrincipal;
import com.my.chat.dto.ChatMessageDto;
import com.my.chat.dto.ChatUserDto;
import com.my.chat.entity.ChatMessage;
import com.my.chat.service.ChatService;
import com.my.chat.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequiredArgsConstructor
public class ChatController {
    private final ChatService chatService;
    private final SimpMessagingTemplate template;

    private String getUsername(Principal principal, Map<String, Object> payload) {
        if (principal != null && principal.getName() != null) {
            return principal.getName();
        }
        if (payload != null && payload.get("username") != null) {
            return (String) payload.get("username");
        }
        return null;
    }

    @MessageMapping("/chat.join")
    public void join(Principal principal,
                     SimpMessageHeaderAccessor headerAccessor,
                     @Payload Map<String, Object> payload) {
        try {
            String username = getUsername(principal, payload);
            String sessionId = headerAccessor.getSessionId();

            if (username == null) {
                log.error("❌ JOIN: username is null");
                return;
            }

            // 강제로 Principal 설정 (convertAndSendToUser 사용)
            headerAccessor.setUser(new StompPrincipal(username));

            // DB에 접속 정보 업데이트
            chatService.connectUser(username, sessionId);

            // 최근 메시지 30개 전송
            List<ChatMessage> recent = chatService.getRecentMessages();
            List<ChatMessageDto> recentDtos = recent.stream()
                    .map(m -> new ChatMessageDto(
                            m.getSender(),
                            m.getContent(),
                            "main",
                            "TALK",
                            null))
                    .collect(Collectors.toList());

            template.convertAndSendToUser(username, "/queue/recent", recentDtos);

            // 온라인 유저 브로드캐스트
            broadcastOnlineUsers();

            log.info("✅ JOIN processed for {} (session {})", username, sessionId);
        } catch (Exception e) {
            log.error("❌ JOIN error: {}", e.getMessage(), e);
        }
    }

    @MessageMapping("/chat.send")
    public void send(Principal principal, @Payload ChatMessageDto dto) {
        try {
            String username = (principal != null && principal.getName() != null)
                    ? principal.getName()
                    : dto.getSenderUsername();

            if (username == null) {
                log.error("❌ SEND: username missing");
                return;
            }

            // DB에서 닉네임 조회
            String nickname = chatService.getNicknameByUsername(username);
            dto.setSender(nickname);

            // DB 저장
            chatService.addMessage(dto);

            // 전체 브로드캐스트
            template.convertAndSend("/topic/chat", dto);

            log.info("💬 SEND processed: {} -> {}", nickname, dto.getContent());
        } catch (Exception e) {
            log.error("❌ SEND error: {}", e.getMessage(), e);
        }
    }

    @MessageMapping("/chat.leave")
    public void leave(Principal principal, SimpMessageHeaderAccessor headerAccessor) {
        try {
            String sessionId = headerAccessor.getSessionId();
            chatService.disconnectUser(sessionId);
            broadcastOnlineUsers();
            log.info("🚪 LEAVE processed for session {}", sessionId);
        } catch (Exception e) {
            log.error("❌ LEAVE error: {}", e.getMessage(), e);
        }
    }

    private void broadcastOnlineUsers() {
        try {
            List<ChatUserDto> onlineUsers = chatService.getOnlineUsers();
            template.convertAndSend("/topic/online-users", onlineUsers);
        } catch (Exception e) {
            log.error("❌ 온라인 유저 브로드캐스트 error: {}", e.getMessage(), e);
        }
    }
}
