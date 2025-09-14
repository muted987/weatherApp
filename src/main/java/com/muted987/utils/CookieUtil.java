package com.muted987.utils;

import jakarta.servlet.http.Cookie;
import org.springframework.beans.factory.annotation.Value;

import static com.muted987.utils.constants.WebRoute.ROOT;

public class CookieUtil {

    @Value("cookie.max-age")
    private static int cookieMaxAge;

    private static final int COOKIE_DEATH_VALUE = 0;

    public static Cookie createCookie(String sessionId){
        Cookie cookie = new Cookie("SESSIONID", sessionId);
        cookie.setPath(ROOT);
        cookie.setHttpOnly(true);
        cookie.setMaxAge(cookieMaxAge);
        return cookie;
    }

    public static Cookie removeCookie() {
        Cookie cookie = new Cookie("SESSIONID", "");
        cookie.setPath(ROOT);
        cookie.setHttpOnly(true);
        cookie.setMaxAge(COOKIE_DEATH_VALUE);
        return cookie;
    }
}
