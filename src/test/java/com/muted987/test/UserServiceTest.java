package com.muted987.test;

import com.muted987.dto.user.UserCreateDto;
import com.muted987.exceptions.NotUniqueUserException;
import com.muted987.models.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest extends BaseIntegrationTest{

    @Test
    public void testRegistration_withValidCredentials_shouldCreateUserInDataBase(){
        UserCreateDto userCreateDto = UserCreateDto.builder()
                .name("John")
                .password("123")
                .build();

        userService.createUser(userCreateDto);

        Optional<User> registeredUser = userRepository.getUserByName("John");
        assertTrue(registeredUser.isPresent());
        assertEquals("John", registeredUser.get().getName());
    }

    @Test
    public void testRegistration_withNotUniqueLogin_shouldRaiseException(){
        UserCreateDto userCreateDto = UserCreateDto.builder()
                .name("John")
                .password("123")
                .build();

        userService.createUser(userCreateDto);

        Assertions.assertThrows(NotUniqueUserException.class, () -> {
            userService.createUser(userCreateDto);
        }, "Username already exists");
    }

}
