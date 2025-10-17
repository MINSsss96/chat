package com.my.chat.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int score;

    @Column(columnDefinition = "TEXT")
    private String content;

    // Many-to-one 관계: Review는 하나의 User가 작성함
    @ManyToOne
    @JoinColumn(name = "users_id")
    private Users users;

    // Many-to-one 관계: Review는 하나의 Company에 속함
    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
}
