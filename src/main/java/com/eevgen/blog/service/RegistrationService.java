package com.eevgen.blog.service;

import com.eevgen.blog.enums.Role;
import com.eevgen.blog.model.RegisterRequest;
import com.eevgen.blog.model.User;
import com.eevgen.blog.repository.RegisterRequestRepository;
import com.eevgen.blog.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Random;

@Service
public class RegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RegisterRequestRepository registerRequestRepository;
    private final EmailService emailService;
    private final EmailValidationService emailValidationService;

    public RegistrationService(UserRepository userRepository,
                               PasswordEncoder passwordEncoder,
                               RegisterRequestRepository registerRequestRepository,
                               EmailService emailService,
                               EmailValidationService emailValidationService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.registerRequestRepository = registerRequestRepository;
        this.emailService = emailService;
        this.emailValidationService = emailValidationService;
    }

    public String showRegistrationForm(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        model.addAttribute("roles", Role.values());

        return "register";
    }

    public String register(RegisterRequest registerRequest, BindingResult  bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            System.out.println("EMAIL: '" + registerRequest.getEmail() + "'");
            bindingResult.getAllErrors().forEach(e -> System.out.println(e));
            model.addAttribute("roles", Role.values());
            return "register";
        }


        if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            bindingResult.rejectValue("email", "error.email.exists", "Email already exists");
            model.addAttribute("roles", Role.values());
            return "register";
        }

        if(registerRequestRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            RegisterRequest registerRequestInDataBase = registerRequestRepository
                    .findByEmail(registerRequest.getEmail()).get();

            registerRequestRepository.delete(registerRequestInDataBase);
        }

        if (emailValidationService.isEmailValid(registerRequest.getEmail())) {

            registerRequest.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
            registerRequest.setConfirmationCode(generateVerificationCode());

            emailService.sendSimpleEmail(registerRequest.getEmail(),
                    "Verification code for eevgenNews.com",
                    "Your verification code is " + registerRequest.getConfirmationCode());

            registerRequestRepository.save(registerRequest);
            return "redirect:/verify?email=" + URLEncoder.encode(registerRequest.getEmail(), StandardCharsets.UTF_8);
        } else {
            bindingResult.rejectValue("email", "error.register.email", "Please enter a valid email address");
            model.addAttribute("roles", Role.values());
            return "register";
        }

    }

    public String generateVerificationCode() {
        Random random = new Random();
        return String.valueOf(
                (new Random()).nextInt(100000, 999999)
        );

    }
}
