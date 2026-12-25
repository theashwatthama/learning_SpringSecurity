package com.SpringSecurity.SecurityPractice.repositories;


import com.SpringSecurity.SecurityPractice.entities.SessionEntity;
import com.SpringSecurity.SecurityPractice.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SessionRepo extends JpaRepository<SessionEntity,Long> {

//    Optional<SessionEntity> findByUser_Id(Long userId);
//
//    boolean existsByUser_IdAndToken(Long userId, String token);


    List<SessionEntity> findByUser(User user);


    Optional<SessionEntity> findByRefreshToken(String refreshToken);
}
