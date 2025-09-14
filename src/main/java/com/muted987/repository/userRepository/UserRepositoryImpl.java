package com.muted987.repository.userRepository;

import com.muted987.exceptions.NotUniqueUserException;
import com.muted987.models.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import org.postgresql.util.PSQLException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import static com.muted987.utils.constants.ExceptionMessages.NOT_UNIQUE_USER_EXCEPTION_MESSAGE;

@Repository
public class UserRepositoryImpl implements UserRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public Optional<User> save(User user){
        try {
            entityManager.persist(user);
            return Optional.of(user);
        } catch (PersistenceException e) {
            if (e.getCause() instanceof PSQLException psqlEx) {
                if ("23505".equals(psqlEx.getSQLState())) {
                    throw new NotUniqueUserException(NOT_UNIQUE_USER_EXCEPTION_MESSAGE);
                }
            }
        } catch (Exception e) {
            return Optional.empty();
        }
        return Optional.empty();
    }

    public Optional<User> getUserByName(String name) {
        String hql = "FROM User m WHERE m.name = :name";
        try {
            return Optional.ofNullable(
                    entityManager.createQuery(hql, User.class)
                            .setParameter("name", name)
                            .getSingleResult());
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public Optional<User> getUserById(Long userId) {
        String hql = "FROM User m WHERE m.id = :id";
        return Optional.ofNullable(
                entityManager.createQuery(hql, User.class)
                        .setParameter("id", userId)
                        .getSingleResult()
        );
    }

    @Transactional
    public void deleteAll() {
        String hql = "DELETE FROM User";
        System.out.println(entityManager.createQuery(hql).executeUpdate());
    }


}
