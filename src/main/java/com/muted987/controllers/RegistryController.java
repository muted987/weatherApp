package com.muted987.controllers;


import com.muted987.dto.user.UserCreateDto;
import com.muted987.dto.user.UserResponseDto;
import com.muted987.services.AuthService;
import com.muted987.services.SessionService;
import com.muted987.services.UserService;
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
@RequestMapping(REGISTRY)
@RequiredArgsConstructor
public class RegistryController {

    private final AuthService authService;
    private final SessionService sessionService;

    @GetMapping
    public String registryView(Model model){
        model.addAttribute("user", new UserCreateDto());
        return REGISTRY;
    }

    @PostMapping
    public String registry(@ModelAttribute @Valid UserCreateDto user,
                           RedirectAttributes redirectAttributes,
                           HttpServletResponse response){
        UserResponseDto createdUser = authService.registryUser(user);
        String sessionId = sessionService.create(createdUser).getId().toString();
        response.addCookie(CookieUtil.createCookie(sessionId));
        redirectAttributes.addFlashAttribute("user", createdUser);
        return REDIRECT+USER_PAGE;
    }
}
