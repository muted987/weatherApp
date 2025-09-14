package com.muted987.repository.sessionRepository;

import com.muted987.models.Session;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class SessionRepositoryImpl implements SessionRepository{

    @PersistenceContext
    private EntityManager entityManager;



    @Override
    public Optional<Session> save(Session session) {
        try {
            entityManager.persist(session);
            return Optional.of(session);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Session> getSessionById(UUID sessionId) {
        String hql = "FROM Session m WHERE m.id = :id";
        try {
            return Optional.of(entityManager.createQuery(hql, Session.class)
                    .setParameter("id", sessionId)
                    .getSingleResult());
        } catch (Exception e){
            return Optional.empty();
        }
    }

    @Override
    public Optional<Session> getSessionByUserId(Long userId) {
        String hql = "SELECT s FROM Session s JOIN s.user u WHERE u.id = :userId AND s.expiresAt > CURRENT_TIMESTAMP";
        try {
            return Optional.of(
                    entityManager.createQuery(hql, Session.class)
                            .setParameter("userId", userId)
                            .getSingleResult()
            );
        }
        catch (Exception e){
            return Optional.empty();
        }
    }

    @Override
    public void deleteAllExpired() {
        String hql = "delete from Session s\n" +
                "where s.expiresAt <= now()";
        try{
            entityManager.createQuery(hql, Session.class).executeUpdate();
        }
        catch (Exception ignored){}
    }

    @Override
    public void delete(UUID sessionId) {
        String hql = "DELETE FROM Session s where s.id = :session";
        try {
            entityManager.createQuery(hql)
                    .setParameter("session", sessionId)
                    .executeUpdate();
        } catch (Exception ignored){}
    }
}
