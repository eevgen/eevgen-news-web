    package com.eevgen.blog.controller;

    import com.eevgen.blog.model.RegisterRequest;
    import com.eevgen.blog.service.RegistrationService;
    import jakarta.validation.Valid;
    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.validation.BindingResult;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.ModelAttribute;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestMapping;

    @Controller
    @RequestMapping("/register")
    public class RegistrationController {

        private final RegistrationService registrationService;

        public RegistrationController(RegistrationService registrationService) {
            this.registrationService = registrationService;
        }

        @GetMapping
        public String showRegistrationForm(Model model) {
            model.addAttribute("registerRequest", new RegisterRequest());
            return registrationService.showRegistrationForm(model);
        }

        @PostMapping
        public String register(@ModelAttribute @Valid RegisterRequest registerRequest,
                               BindingResult bindingResult,
                               Model model) {
            return registrationService.register(registerRequest, bindingResult, model);
        }


    }
