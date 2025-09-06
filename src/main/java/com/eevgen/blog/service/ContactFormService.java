package com.eevgen.blog.service;

import com.eevgen.blog.model.ContactFormRequest;
import com.eevgen.blog.repository.ContactFormRepository;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class ContactFormService {

    private static final String CONFIRMATION_EMAIL_SUBJECT = "Contact Request Confirmation";
    private static final String CONFIRMATION_EMAIL_TEXT_FORMAT =
            "Thank you for contacting us!\n\n" +
                    "Your message:\n%s\n\n" +
                    "We will get back to you shortly.";

    private final ContactFormRepository contactFormRepository;
    private final EmailValidationService emailValidationService;
    private final EmailService emailService;

    public ContactFormService(ContactFormRepository contactFormRepository, EmailValidationService emailValidationService, EmailService emailService) {
        this.contactFormRepository = contactFormRepository;
        this.emailValidationService = emailValidationService;
        this.emailService = emailService;
    }

    public String sendRequest(ContactFormRequest contactFormRequest,
                              BindingResult bindingResult,
                              Model model) {
        if(!canSendRequest(contactFormRequest)) {
            model.addAttribute("errorMessage", "You can send only one message per hour. Please try later.");
            return "contact";
        }

        if(bindingResult.hasErrors()) {
            return "contact";
        }

        if(!emailValidationService.isEmailValid(contactFormRequest.getEmail())) {
            model.addAttribute("contactForm", contactFormRequest);
            bindingResult.rejectValue("email", "error.email", "Please enter a valid email address");
            return "contact";
        }
        contactFormRequest.setDate(LocalDate.now());
        contactFormRequest.setTime(LocalTime.now());

        contactFormRepository.save(contactFormRequest);

        emailService.sendSimpleEmail(contactFormRequest.getEmail(),
                CONFIRMATION_EMAIL_SUBJECT,
                String.format(CONFIRMATION_EMAIL_TEXT_FORMAT, contactFormRequest.getMessage()));

        model.addAttribute("successMessage", "Your message has been sent successfully!");
        model.addAttribute("contactForm", new ContactFormRequest());
        return "redirect:/";
    }

    public boolean canSendRequest(ContactFormRequest contactFormRequest) {
        Optional<ContactFormRequest> lastRequest = contactFormRepository.findTopByEmailOrderByTimeDesc(contactFormRequest.getEmail());

        if(lastRequest.isEmpty()) {
            return true;
        }

        LocalTime lastRequestTime = lastRequest.get().getTime();
        return Duration.between(lastRequestTime, LocalTime.now()).toHours() >= 1;
    }

}
