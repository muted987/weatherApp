package com.muted987.services;

import com.muted987.dto.user.UserCreateDto;
import com.muted987.dto.user.UserLoginDto;
import com.muted987.dto.user.UserResponseDto;
import com.muted987.exceptions.IncorrectPasswordException;
import com.muted987.mapper.UserMapper;
import com.muted987.models.User;
import com.muted987.utils.BcryptUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

import static com.muted987.utils.constants.ExceptionMessages.INCORRECT_PASSWORD_EXCEPTION_MESSAGE;

@Controller
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserResponseDto authUser(@Valid UserLoginDto loginUser) {
        User user = userService.getUserByName(loginUser);
        if (authenticate(loginUser.getPassword(), user.getPassword())){
            return userMapper.toUserResponseDto(user);
        } else {
            throw new IncorrectPasswordException(INCORRECT_PASSWORD_EXCEPTION_MESSAGE);
        }
    }

    private boolean authenticate(String loginPassword, String userPassword){
        return BcryptUtil.checkPassword(loginPassword, userPassword);
    }

    public UserResponseDto registryUser(UserCreateDto user) {
        return userService.createUser(user);
    }
}
