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
@Table(name = "company")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String address;

    private String since; // 설립년도, 필요 시 LocalDate로 변경 가능

    private String benefits; // 복리후생

    private String website;

    private String industry; // 업종

    private String ceo; // 대표자명

    private String photo; // 기업사진 URL 또는 파일 경로

    // 연관관계: users (즐겨찾기)
    @OneToMany(mappedBy = "company")
    private List<Users> users;

    // 연관관계: job_postings (공고)
    @OneToMany(mappedBy = "company")
    private List<JobPosting> jobPostings;

    // 연관관계: review (리뷰)
    @OneToMany(mappedBy = "company")
    private List<Review> reviews;
}
