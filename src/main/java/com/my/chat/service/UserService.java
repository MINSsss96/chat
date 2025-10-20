package com.my.chat.service;


import com.my.chat.dto.UsersDto;
import com.my.chat.entity.Company;
import com.my.chat.entity.User;
import com.my.chat.entity.Users; // ✅ Users로 import
import com.my.chat.repository.CompanyRepository;
import com.my.chat.repository.UserRepository;
import com.my.chat.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UsersRepository usersRepository;
    private final CompanyRepository companyRepository; // <- 주입


    public Optional<User> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> u.getPassword().equals(password));
    }

    public String getNicknameByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(u -> u.getNickname())
                .orElse("Unknown");
    }

    public Users registerUser(Users user) {
        if(usersRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("이미 등록된 이메일입니다.");
        }
        return usersRepository.save(user);
    }
    public Users registerUser(UsersDto dto) {
        Users user = Users.builder()
                .name(dto.getName())
                .nickname(dto.getNickname())
                .phone(dto.getPhone())
                .dob(dto.getDob())
                .age(dto.getAge())
                .email(dto.getEmail())
                .password(dto.getPassword()) // 나중에 BCrypt로 암호화 추천
                .address(dto.getAddress())
                .location(dto.getLocation())
                .careerLevel(dto.getCareerLevel())
                .education(dto.getEducation())
                .position(dto.getPosition())
                .role(dto.getRole() != null ? dto.getRole() : "USER")
                .build();

        // companyId가 있으면 Company 객체 매핑
        if (dto.getCompanyId() != null) {
            Company company = companyRepository.findById(dto.getCompanyId())
                    .orElseThrow(() -> new IllegalArgumentException("회사 없음"));
            user.setCompany(company);
        }

        return usersRepository.save(user);
    }
}
