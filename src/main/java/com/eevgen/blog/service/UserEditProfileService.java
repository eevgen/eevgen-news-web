package com.eevgen.blog.service;

import com.eevgen.blog.context.CurrentUserSessionHolder;
import com.eevgen.blog.model.EditProfileRequest;
import com.eevgen.blog.model.UserProfile;
import com.eevgen.blog.repository.UserProfileRepository;
import com.eevgen.blog.service.s3.S3Service;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import java.io.IOException;

@Service
public class UserEditProfileService {

    private final UserProfileRepository userProfileRepository;
    private final CurrentUserSessionHolder currentUserSessionHolder;
    private final S3Service s3Service;

    public UserEditProfileService(UserProfileRepository userProfileRepository,
                                  CurrentUserSessionHolder currentUserSessionHolder, S3Service s3Service) {
        this.userProfileRepository = userProfileRepository;
        this.currentUserSessionHolder = currentUserSessionHolder;
        this.s3Service = s3Service;
    }

    public String showEditProfileForm(Model model, HttpServletRequest request) {
        UserProfile currentUserProfile = currentUserSessionHolder.getCurrentUserProfile();

        EditProfileRequest editProfileRequest = new EditProfileRequest();
        editProfileRequest.setFullName(currentUserProfile.getFullName());
        editProfileRequest.setNickname(currentUserProfile.getNickname());
        editProfileRequest.setBio(currentUserProfile.getBio());
        editProfileRequest.setImageUrl(currentUserProfile.getImageUrl());

        model.addAttribute("editProfileRequest", editProfileRequest);
        model.addAttribute("referer", request.getHeader("Referer"));

        return "edit_profile";
    }

    @Transactional
    public String editUserProfilePage(EditProfileRequest editProfileRequest, BindingResult bindingResult) {

        String filename = editProfileRequest.getImageFile().getOriginalFilename();
        if (filename == null || !filename.toLowerCase().endsWith(".jpg")) {
            bindingResult.rejectValue("imageFile", "imageFile.invalidExtension", "File must end with .jpg");
            return "edit_profile";
        }

        if ((editProfileRequest.getImageFile() == null || editProfileRequest.getImageFile().isEmpty())
                && (editProfileRequest.getImageUrl() == null || editProfileRequest.getImageUrl().isEmpty())) {
            bindingResult.rejectValue("imageFile", "imageFile.required", "Please upload avatar image");
            return "edit_profile";
        }

        if(bindingResult.hasErrors()) {
            return "edit_profile";
        }


        String imageUrl = editProfileRequest.getImageUrl();

        if(editProfileRequest.getImageFile() != null && !editProfileRequest.getImageFile().isEmpty()) {
            try {
                imageUrl = s3Service.uploadFile(editProfileRequest.getImageFile(), "logo", true);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        UserProfile currentUserProfile = currentUserSessionHolder.getCurrentUserProfile();

        currentUserProfile.setFullName(editProfileRequest.getFullName());
        currentUserProfile.setBio(editProfileRequest.getBio());
        currentUserProfile.setImageUrl(imageUrl);
        currentUserProfile.setImageFile(editProfileRequest.getImageFile());

        if(!editProfileRequest.getNickname().equals(currentUserProfile.getNickname())
            && userProfileRepository.existsByNickname(editProfileRequest.getNickname())) {
            bindingResult.rejectValue("nickname", "nickname.exists", "Nickname already exists");
            return "edit_profile";
        }

        currentUserProfile.setNickname(editProfileRequest.getNickname());

        userProfileRepository.save(currentUserProfile);

        return "redirect:/profile/me";
    }

}
