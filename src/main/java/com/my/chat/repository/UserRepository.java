package com.my.chat.repository;

import com.my.chat.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // username으로 유저 조회
    Optional<User> findByUsername(String username);

    // 온라인 상태인 유저 목록 조회
    List<User> findByOnlineTrue();

    // sessionId로 유저 조회
    Optional<User> findBySessionId(String sessionId);


}