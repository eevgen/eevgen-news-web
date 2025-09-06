package com.eevgen.blog.service;

import com.eevgen.blog.model.RegisterRequest;
import com.eevgen.blog.model.User;
import com.eevgen.blog.model.UserProfile;
import com.eevgen.blog.repository.RegisterRequestRepository;
import com.eevgen.blog.repository.UserProfileRepository;
import com.eevgen.blog.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.Optional;

@Service
public class VerificationService {

    private final RegisterRequestRepository registerRequestRepository;
    private final UserRepository userRepository;
    private final UserProfileService userProfileService;
    private final UserProfileRepository userProfileRepository;

    public VerificationService(RegisterRequestRepository registerRequestRepository,
                               UserRepository userRepository,
                               UserProfileService userProfileService,
                               UserProfileRepository userProfileRepository) {
        this.registerRequestRepository = registerRequestRepository;
        this.userRepository = userRepository;
        this.userProfileService = userProfileService;
        this.userProfileRepository = userProfileRepository;
    }

    public String showVerificationForm(String email, Model model) {
        model.addAttribute("email", email);
        return "verify";
    }

    public String verifyRegistration(String email, String code, Model model) {

        if(code == null || code.isBlank()) {
            model.addAttribute("email", email);
            model.addAttribute("codeError", "Verification code is required");
            return "verify";
        }

        Optional<RegisterRequest> registerRequestOptional = registerRequestRepository.findByEmail(email);

        if(registerRequestOptional.isPresent() &&
                registerRequestOptional.get().getConfirmationCode().equals(code)) {

            RegisterRequest request = registerRequestOptional.get();
            User user = new User();
            user.setEmail(request.getEmail());
            user.setPassword(request.getPassword());
            user.setRole(request.getRole());

            userRepository.save(user);

            UserProfile userProfile = new UserProfile();

            userProfile.setUser(user);
            userProfile.setNickname(userProfileService.generateStartUsername());

            userProfileRepository.save(userProfile);

            registerRequestRepository.delete(request);

            return "redirect:/login?verified";
        }
        model.addAttribute("email", email);
        model.addAttribute("codeError", "Invalid verification code");
        return "verify";
    }

}
