package com.my.chat.controller;

import com.my.chat.dto.UsersDto;
import com.my.chat.entity.Users;
import com.my.chat.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RequiredArgsConstructor
public class UsersController {

    private final UserService usersService;

    // 회원가입 폼 페이지
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("users", new Users()); // <- 여기가 핵심
        return "register"; // register.html 반환
    }

    // 회원가입 처리
    @PostMapping("/register")
    public String register(@ModelAttribute("users") @Valid UsersDto dto, Model model) {
        try {
            Users user = usersService.registerUser(dto);
            return "redirect:/success";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
    // 회원가입 성공 페이지
    @GetMapping("/success")
    public String showSuccessPage() {
        return "success"; // templates/success.html
    }
}
