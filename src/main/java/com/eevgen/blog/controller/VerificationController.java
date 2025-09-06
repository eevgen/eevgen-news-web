    package com.eevgen.blog.controller;

    import com.eevgen.blog.service.VerificationService;
    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RequestParam;

    @Controller
    @RequestMapping("/verify")
    public class VerificationController {

        private final VerificationService verificationService;

        public VerificationController(VerificationService verificationService) {
            this.verificationService = verificationService;
        }

        @GetMapping
        public String showVerificationForm(@RequestParam String email, Model model) {
            return verificationService.showVerificationForm(email, model);
        }

        @PostMapping
        public String verifyRegistration(@RequestParam String email,
                                         @RequestParam("verification_code") String verificationCode,
                                         Model model) {
            return verificationService.verifyRegistration(email, verificationCode, model);
        }

    }
