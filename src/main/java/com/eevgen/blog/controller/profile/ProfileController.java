package com.eevgen.blog.controller.profile;

import com.eevgen.blog.service.UserProfileService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProfileController {

    private final UserProfileService  userProfileService;

    public ProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @GetMapping("/profile/me")
    public String myProfile(Model model) {
        return userProfileService.showProfile(model, "me");
    }

    @PostMapping("/profile/me")
    String transferToEditProfilePage() {
        return "redirect:/profile/edit";
    }

    @GetMapping("profile/{nickname}")
    public String openProfile(Model model, @PathVariable String nickname) {
        return userProfileService.showProfile(model, nickname);
    }

}
