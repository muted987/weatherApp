package com.muted987.repository.userRepository;

import com.muted987.models.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface UserRepository {

    Optional<User> save(User user);

    Optional<User> getUserByName(String userName);

    Optional<User> getUserById(Long userId);

    void deleteAll();
}
