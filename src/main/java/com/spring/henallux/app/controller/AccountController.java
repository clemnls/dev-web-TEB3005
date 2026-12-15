package com.spring.henallux.app.controller;

import com.spring.henallux.app.exception.CountryNotFoundException;
import com.spring.henallux.app.exception.InvalidPasswordException;
import com.spring.henallux.app.exception.UserNotFoundException;
import com.spring.henallux.app.model.AccountForm;
import com.spring.henallux.app.model.Client;
import com.spring.henallux.app.model.PasswordForm;
import com.spring.henallux.app.service.ClientService;
import com.spring.henallux.app.service.CountryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.AuthenticationUserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/account")
public class AccountController {

    private final ClientService clientService;
    private final CountryService countryService;

    @Autowired
    public AccountController(ClientService clientService, CountryService countryService) {
        this.clientService = clientService;
        this.countryService = countryService;
    }

    @GetMapping
    public String get(Authentication authentication, Model model) {
        Client client = clientService.findByEmail(authentication.getName());

        model.addAttribute("currentPage", "profile");

        AccountForm form = new AccountForm(client.getFirstname(), client.getLastname(), client.getPhone(),
                client.getAddress().getStreetName(), client.getAddress().getStreetNumber(),
                client.getAddress().getBoxNumber(), client.getAddress().getLocality().getPostalCode(),
                client.getAddress().getLocality().getName(), client.getAddress().getLocality().getCountry().getName());

        model.addAttribute("accountForm", form);
        model.addAttribute("email", client.getEmail());
        model.addAttribute("countries", countryService.getAllCountries());
        return "account";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("accountForm") AccountForm form,
                         final BindingResult result, Model model,
                         Authentication authentication) {
        String email = authentication.getName();

        model.addAttribute("email", email);
        model.addAttribute("countries", countryService.getAllCountries());

        if (result.hasErrors()) {
            return "account";
        }

        try {
            clientService.update(email, form);
        } catch (UserNotFoundException user) {
            return "redirect:/login";
        } catch (CountryNotFoundException e) {
            result.rejectValue("country", "register.country.unknown");
            return "account";
        }

        return "redirect:/account?updated";
    }

    @GetMapping("/password")
    public String passwordForm(Model model) {
        model.addAttribute("passwordForm", new PasswordForm());
        model.addAttribute("currentPage", "password");
        return "account-password";
    }

    @PostMapping("/password")
    public String changePassword(@Valid @ModelAttribute("passwordForm") PasswordForm form,
                                 BindingResult result, Authentication authentication,
                                 Model model) {

        model.addAttribute("currentPage", "password");

        if (result.hasErrors()) {
            return "account-password";
        }
        String email = authentication.getName();
        try {
            clientService.changePassword(email, form.getCurrentPassword(), form.getNewPassword());
        } catch (UserNotFoundException e) {
            return "redirect:/login";
        } catch (InvalidPasswordException e) {
            result.rejectValue("currentPassword", "password.current.wrong");
            return "account-password";
        }
        return "redirect:/account?changed";
    }
}