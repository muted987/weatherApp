package com.muted987.controllers;


import com.muted987.services.LocationService;
import com.muted987.services.SessionService;
import com.muted987.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import static com.muted987.utils.constants.WebRoute.*;


@Controller
@RequiredArgsConstructor
@RequestMapping(USER_PAGE)
public class UserPageController {

    private final UserService userService;
    private final SessionService sessionService;
    private final LocationService locationService;

    @GetMapping
    public String view(@CookieValue(name="SESSIONID", required = false) String sessionId,
                       Model model){
        if (sessionId == null) {
            return REDIRECT+ LOGIN;
        }
        Long userId = sessionService.getUserIdBySessionId(sessionId);
        if (userId == null) {
            return REDIRECT+LOGIN;
        }
        model.addAttribute("weatherDatas", locationService.getAllLocationsOfUser(sessionId));
        model.addAttribute("user", userService.getUserById(userId));
        model.addAttribute("authorized", true);
        return USER_PAGE;
    }

    @PostMapping
    public String deleteLocation(@CookieValue(name="SESSIONID", required = false) String sessionId,
                                 Model model,
                                 HttpServletRequest request){
        String locationName = request.getParameter("locationName");
        locationService.removeLocation(locationName, sessionId);
        return REDIRECT+USER_PAGE;
    }

}
