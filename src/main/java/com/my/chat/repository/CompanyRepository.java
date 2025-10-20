package com.my.chat.repository;

import com.my.chat.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    // 필요하다면 커스텀 쿼리 메서드도 추가 가능
    Optional<Company> findByName(String name);
}
