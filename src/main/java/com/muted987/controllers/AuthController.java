package com.muted987.controllers;


import com.muted987.dto.user.UserLoginDto;
import com.muted987.dto.user.UserResponseDto;
import com.muted987.services.AuthService;
import com.muted987.services.SessionService;
import com.muted987.utils.CookieUtil;
import com.muted987.utils.constants.WebRoute;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import static com.muted987.utils.constants.WebRoute.*;

@Controller
@RequiredArgsConstructor
@RequestMapping(LOGIN)
public class AuthController {

    private final SessionService sessionService;
    private final AuthService authService;


    @GetMapping
    public String loginView(Model model){
        model.addAttribute("user", new UserLoginDto());
        return LOGIN;
    }

    @PostMapping
    public String login(@ModelAttribute @Valid UserLoginDto user,
                        RedirectAttributes redirectAttributes,
                        HttpServletResponse response) {
        UserResponseDto existingUser = authService.authUser(user);
        String sessionId = sessionService.getSession(existingUser).getId().toString();
        response.addCookie(CookieUtil.createCookie(sessionId));
        redirectAttributes.addFlashAttribute("user", existingUser);
        return (REDIRECT+USER_PAGE);
    }


}
