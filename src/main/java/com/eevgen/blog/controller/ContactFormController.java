package com.eevgen.blog.controller;

import com.eevgen.blog.model.ContactFormRequest;
import com.eevgen.blog.service.ContactFormService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/contact")
public class ContactFormController {

    private final ContactFormService contactFormService;

    public ContactFormController(ContactFormService contactFormService) {
        this.contactFormService = contactFormService;
    }

    @GetMapping
    public String contactPage(Model model) {
        model.addAttribute("contactForm", new ContactFormRequest());
        return "contact";
    }

    @PostMapping
    public String sendRequest(@ModelAttribute("contactForm") @Valid ContactFormRequest contactForm,
                              BindingResult bindingResult,
                              Model model) {
        return  contactFormService.sendRequest(contactForm, bindingResult, model);
    }

}
