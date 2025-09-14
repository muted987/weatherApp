package com.muted987.controllers;


import com.muted987.exceptions.IncorrectPasswordException;
import com.muted987.exceptions.NotUniqueLocationException;
import com.muted987.exceptions.NotUniqueUserException;
import com.muted987.exceptions.UserNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.Map;

import static com.muted987.utils.constants.WebRoute.*;

@ControllerAdvice
public class ExceptionHandlerController {

    @ExceptionHandler(UserNotFoundException.class)
    public String handleLoginUserNotFoundException(UserNotFoundException ex,
                                     RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("nameError", ex.getMessage());
        return REDIRECT+LOGIN;
    }
    @ExceptionHandler(NotUniqueUserException.class)
    public String handleRegistrationUserAlreadyExistException(NotUniqueUserException ex,
                                                              RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("nameError", ex.getMessage());
        return REDIRECT+USER_PAGE;
    }

    @ExceptionHandler(IncorrectPasswordException.class)
    public String handleLoginIncorrectPasswordException(IncorrectPasswordException ex,
                                                        RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("passwordError", ex.getMessage());
        return REDIRECT+LOGIN;
    }

    @ExceptionHandler(NotUniqueLocationException.class)
    public String handleNotUniqueLocation(NotUniqueLocationException ex,
                                          RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("locationUniqueError", ex.getMessage());
        redirectAttributes.addFlashAttribute("locationName", ex.getLocationName());
        return REDIRECT+WEATHER+"location=" + ex.getLocationName();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public String handleValidationException(MethodArgumentNotValidException ex,
                                            RedirectAttributes redirectAttributes,
                                            HttpServletRequest request){
        String source = request.getParameter("_source");
        String redirectUrl = "index";
        if ("registry".equals(source)) {
            redirectUrl = "registry";
        } else if ("login".equals(source)) {
            redirectUrl = "login";
        }
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName + "Error", errorMessage);
        });
        redirectAttributes.addFlashAttribute("errors", errors);
        errors.forEach(redirectAttributes::addFlashAttribute);
        if (ex.getBindingResult().getTarget() != null) {
            redirectAttributes.addFlashAttribute("user", ex.getBindingResult().getTarget());
        }
        return REDIRECT+redirectUrl;
    }
    @ExceptionHandler(RuntimeException.class)
    public String handlingOthersException(RuntimeException e){
        return ERROR;
    }

}
