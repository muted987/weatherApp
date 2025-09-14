package com.muted987.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import static com.muted987.utils.constants.WebRoute.INDEX;
import static com.muted987.utils.constants.WebRoute.ROOT;


@Controller
@RequestMapping(ROOT)
public class rootController {

    @GetMapping
    public String getView(){
        return INDEX;
    }

}
