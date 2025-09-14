package com.muted987.repository.sessionRepository;

import com.muted987.models.Session;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

public interface SessionRepository {

    Optional<Session> save(Session session);

    Optional<Session> getSessionById(UUID sessionId);

    Optional<Session> getSessionByUserId(Long userId);

    void deleteAllExpired();

    void delete(UUID sessionId);

}
