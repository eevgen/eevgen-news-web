package com.eevgen.blog.controller;

import com.eevgen.blog.service.HomePageService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


    @Controller
    public class MainController {

        private final HomePageService homePageService;

        public MainController(HomePageService homePageService) {
            this.homePageService = homePageService;
        }

        @GetMapping("/")
        public String showRegisterForm() {
            return homePageService.showRegisterForm();
        }

    }
