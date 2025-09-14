package com.muted987.mapper;

import com.muted987.dto.user.UserCreateDto;
import com.muted987.dto.user.UserLoginDto;
import com.muted987.dto.user.UserResponseDto;
import com.muted987.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper{

    User fromUserLoginDto(UserLoginDto userLoginDto);
    User fromUserCreateDto(UserCreateDto userCreateDto);
    User fromUserResponseDto(UserResponseDto userResponseDto);
    UserResponseDto toUserResponseDto(User user);
}
