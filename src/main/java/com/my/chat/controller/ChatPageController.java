package com.my.chat.controller;

import com.my.chat.entity.User;
import com.my.chat.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ChatPageController {
    private final UserRepository userRepo;
    @GetMapping("/chat")
    public String chatPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        if (userDetails == null) {
            return "redirect:/login";
        }

        String username = userDetails.getUsername();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        // Model에 username과 nickname 추가 → Thymeleaf에서 사용
        model.addAttribute("username", user.getUsername());
        model.addAttribute("nickname", user.getNickname());

        return "chat"; // chat.html
    }
}
