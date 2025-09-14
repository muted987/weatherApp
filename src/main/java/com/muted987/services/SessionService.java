package com.muted987.services;

import com.muted987.dto.user.UserResponseDto;
import com.muted987.mapper.UserMapper;
import com.muted987.models.Session;
import com.muted987.repository.sessionRepository.SessionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class SessionService {

    @Value("session.duration")
    public static int durationOfSession;

    private final SessionRepository sessionRepository;
    private final UserMapper userMapper;

    public Session create(UserResponseDto user){
        Session session = Session.builder()
                .expiresAt(LocalDateTime.now().plusSeconds(durationOfSession))
                .user(userMapper.fromUserResponseDto(user))
                .build();
        return sessionRepository.save(session).orElseThrow();
    }
    public Session getSession(UserResponseDto userResponseDto){
        return sessionRepository.getSessionByUserId(
                userMapper.fromUserResponseDto(userResponseDto).getId())
                .orElse(create(userResponseDto)
                );
    }
    public Long getUserIdBySessionId(String sessionId){
        return sessionRepository
                .getSessionById(UUID.fromString(sessionId)).orElseThrow()
                .getUser().getId();
    }

    public void removeSession(String sessionId) {
        sessionRepository.delete(UUID.fromString(sessionId));
    }
}
