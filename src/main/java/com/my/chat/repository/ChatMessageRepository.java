package com.my.chat.repository;

import com.my.chat.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    // 최근 30개 메시지를 생성 시간 역순으로 조회
    List<ChatMessage> findTop30ByOrderByCreatedAtDesc();
}