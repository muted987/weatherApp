package com.muted987.services;


import com.muted987.dto.user.UserCreateDto;
import com.muted987.dto.user.UserLoginDto;
import com.muted987.dto.user.UserResponseDto;
import com.muted987.exceptions.NotUniqueUserException;
import com.muted987.exceptions.UserNotFoundException;
import com.muted987.mapper.UserMapper;
import com.muted987.models.User;
import com.muted987.repository.userRepository.UserRepository;
import com.muted987.repository.userRepository.UserRepositoryImpl;
import com.muted987.utils.BcryptUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.muted987.utils.constants.ExceptionMessages.USER_NOT_FOUND_EXCEPTION;


@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponseDto createUser(UserCreateDto userCreateDto){
        userCreateDto.setPassword(BcryptUtil.hashPassword(userCreateDto.getPassword()));
        User user = userMapper.fromUserCreateDto(userCreateDto);
        if (userRepository.getUserByName(user.getName()).isEmpty()){
            return userMapper.toUserResponseDto(userRepository.save(user).get());
        } else {
            throw new NotUniqueUserException("Username already exists");
        }
    }

    public User getUserByName(UserLoginDto user) {
        return userRepository.getUserByName(
                        userMapper.fromUserLoginDto(user)
                                .getName())
                        .orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND_EXCEPTION));
    }

    public UserResponseDto getUserById(Long userId) {
        return userMapper.toUserResponseDto(
                userRepository.getUserById(userId)
                        .orElseThrow()
        );
    }

}
