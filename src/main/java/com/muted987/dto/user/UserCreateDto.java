package com.muted987.dto.user;

import lombok.*;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCreateDto{

    @NotNull
    private Long id;
    @NotNull
    @NotBlank
    @Length(min=5,max=20, message = "Length must be between 5 and 20 symbols")
    private String name;
    @NotNull
    @NotBlank
    private String password;

}

