package com.SpringSecurity.SecurityPractice.services;

import com.SpringSecurity.SecurityPractice.entities.SessionEntity;
import com.SpringSecurity.SecurityPractice.entities.User;
import com.SpringSecurity.SecurityPractice.repositories.SessionRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepo sessionRepo;

//    @Transactional
//    public void createOrReplaceSession(User user,String token) {
//        SessionEntity session = sessionRepo.findByUser_Id(user.getId()).orElseGet(SessionEntity::new);
//
//        session.setUser(user);
//        session.setToken(token);
//
//        sessionRepo.save(session);
//    }
//
//    public boolean isSessionValid(Long userId, String token) {
//        return sessionRepo.existsByUser_IdAndToken(userId,token);
//    }

    @Transactional
    public void generateNewToken(User user,String refreshToken){

        int sessionLimit= user.getSessionLimitCount();
        if (sessionLimit<1){
            throw new IllegalStateException("Invalid Session Limit");
        }
        List<SessionEntity> userSessions=new ArrayList<>(sessionRepo.findByUser(user));
        userSessions.sort(Comparator.comparing(SessionEntity::getLastUsed));
        while (userSessions.size()>=sessionLimit){
            SessionEntity leastRecentlyUsedSession = userSessions.remove(0);
            sessionRepo.delete(leastRecentlyUsedSession);
        }

        SessionEntity newSession = SessionEntity.builder()
                .user(user)
                .refreshToken(refreshToken)
                .build();
        sessionRepo.save(newSession);
    }

    public void validateSession(String refreshToken){
        SessionEntity session = sessionRepo.findByRefreshToken(refreshToken)
                .orElseThrow(()->new SessionAuthenticationException("Session Not Found For Refresh Token "+refreshToken));

        session.setLastUsed(LocalDateTime.now());
        sessionRepo.save(session);

    }

    @Transactional
    public void deleteSession(String refreshToken){
        sessionRepo.findByRefreshToken(refreshToken).ifPresent(sessionRepo::delete);
    }



}

















