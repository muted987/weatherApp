package com.muted987.controllers;


import com.muted987.services.SessionService;
import com.muted987.utils.CookieUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import static com.muted987.utils.constants.WebRoute.LOGIN;
import static com.muted987.utils.constants.WebRoute.REDIRECT;
import static com.muted987.utils.constants.WebRoute.LOGOUT;

@Controller
@RequestMapping(LOGOUT)
@RequiredArgsConstructor
public class LogoutController {

    private final SessionService sessionService;

    @GetMapping
    public String logout(@CookieValue(name="SESSIONID", required = false) String sessionId,
                         HttpServletResponse response){
        sessionService.removeSession(sessionId);
        response.addCookie(CookieUtil.removeCookie());
        return REDIRECT+LOGIN;
    }

}
