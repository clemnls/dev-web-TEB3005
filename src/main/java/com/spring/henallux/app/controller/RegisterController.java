package com.spring.henallux.app.controller;

import com.spring.henallux.app.configuration.WebSecurityConfiguration;
import com.spring.henallux.app.exception.CountryNotFoundException;
import com.spring.henallux.app.exception.EmailAlreadyUsedException;
import com.spring.henallux.app.model.RegisterForm;
import com.spring.henallux.app.service.ClientService;
import com.spring.henallux.app.service.CountryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(WebSecurityConfiguration.REGISTER_PAGE_URL)
public class RegisterController {
    private final ClientService clientService;
    private final CountryService countryService;

    public RegisterController(ClientService clientService,
                              CountryService countryService) {
        this.clientService = clientService;
        this.countryService = countryService;
    }

    @GetMapping
    public String showRegisterForm(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        model.addAttribute("countries", countryService.getAllCountries());
        return "register";
    }

    @PostMapping
    public String register(
            @Valid @ModelAttribute("registerForm") RegisterForm form,
            BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("countries", countryService.getAllCountries());
            return "register";
        }

        try {
            clientService.register(form);

        } catch (EmailAlreadyUsedException e) {
            result.rejectValue("email", "register.email.taken");
            model.addAttribute("countries", countryService.getAllCountries());
            return "register";

        } catch (CountryNotFoundException e) {
            result.rejectValue("country", "register.country.unknown");
            model.addAttribute("countries", countryService.getAllCountries());
            return "register";
        }

        return "redirect:" + WebSecurityConfiguration.LOGIN_PAGE_URL + "?registered";
    }
}