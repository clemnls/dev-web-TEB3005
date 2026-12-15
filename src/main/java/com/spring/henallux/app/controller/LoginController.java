package com.spring.henallux.app.controller;

import com.spring.henallux.app.configuration.WebSecurityConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(WebSecurityConfiguration.LOGIN_PAGE_URL)
public class LoginController {
    @GetMapping
    public String login(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            return "redirect:/account";
        }
        return "login";
    }
}