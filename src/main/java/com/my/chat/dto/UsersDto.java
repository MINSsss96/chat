package com.my.chat.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class UsersDto {
    @NotBlank(message = "이름을 입력하세요")
    private String name;

    private String nickname;

    private String phone;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;

    private Integer age;

    @Email(message = "유효한 이메일을 입력하세요")
    private String email;

    @NotBlank(message = "비밀번호를 입력하세요")
    private String password;

    private String address;

    private String location;

    private String careerLevel;

    private String education;

    private String position;

    private Long companyId; // 회원가입 폼에서는 company 객체 전체가 아니라 id만 받아도 충분

    private String role; // 기본값 USER 등
}
