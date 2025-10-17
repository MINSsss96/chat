package com.my.chat.entity;


import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")

public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String nickname;

    private String phone;

    private String dob; // 생년월일

    private String age; // 나이

    private String email;

    private String password;

    private String address; // 주소

    private String location; // 위치

    private String careerLevel; // 경력 수준

    private String education; // 교육 수준

    private String position; // 직무

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company; // 연관된 회사

    @OneToMany(mappedBy = "users")
    private List<Review> reviews; // 작성한 리뷰들

    @OneToMany(mappedBy = "users")
    private List<JobPosting> jobPostings; // 지원한 구직 공고들

    private String role; // 역할 (예: admin, user 등)
}

