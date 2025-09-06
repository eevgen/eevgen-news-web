package com.eevgen.blog.controller.profile;

import com.eevgen.blog.model.EditProfileRequest;
import com.eevgen.blog.service.UserEditProfileService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/profile/edit")
public class EditProfileController {

    private final UserEditProfileService userEditProfileService;

    public EditProfileController(UserEditProfileService userEditProfileService) {
        this.userEditProfileService = userEditProfileService;
    }

    @GetMapping
    public String showEditProfilePage(Model model,  HttpServletRequest request) {
        return userEditProfileService.showEditProfileForm(model,  request);
    }

    @PostMapping
    public String editProfilePage(@ModelAttribute("editProfileRequest") @Valid EditProfileRequest editProfileRequest,
                                  BindingResult bindingResult) {
        return userEditProfileService.editUserProfilePage(editProfileRequest, bindingResult);
    }



}
