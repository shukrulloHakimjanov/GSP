package com.spring.gsp.repository;

import com.spring.gsp.constant.enums.Gender;
import com.spring.gsp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("""
    SELECT u FROM User u
    WHERE (:pinfl IS NULL OR :pinfl = '' OR u.pinfl LIKE CONCAT('%', :pinfl, '%'))
      AND (:gender IS NULL OR u.gender = :gender)
      AND (:citizenship IS NULL OR :citizenship = '' 
           OR LOWER(u.citizenship) LIKE LOWER(CONCAT('%', :citizenship, '%')))
      AND (:name IS NULL OR :name = '' 
           OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :name, '%')))
      AND (:deathDate IS NULL OR u.deathDate = :deathDate)
""")
    Page<User> findAllWithFilter(
            @Param("name") String name,
            @Param("pinfl") String pinfl,
            @Param("gender") Gender gender,
            @Param("citizenship") String citizenship,
            @Param("deathDate") LocalDate deathDate,
            Pageable pageable
    );

}
