package com.my.chat.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "job_postings")
public class JobPosting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDate startDate;

    private LocalDate endDate;

    private String location;

    private String careerLevel;

    private String education;

    // Many-to-one 관계: JobPosting은 하나의 회사에 속함
    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    // Many-to-one 관계: JobPosting은 하나의 User에 속함 (하나의 공고에 한 명의 사용자가 지원)
    @ManyToOne
    @JoinColumn(name = "users_id")
    private Users users;
}
