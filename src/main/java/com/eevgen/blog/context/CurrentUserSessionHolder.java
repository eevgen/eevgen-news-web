package com.eevgen.blog.context;


import com.eevgen.blog.model.User;
import com.eevgen.blog.model.UserProfile;
import com.eevgen.blog.repository.UserProfileRepository;
import com.eevgen.blog.service.UserService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class CurrentUserSessionHolder {

    private User currentUser;
    private UserProfile currentUserProfile;
    private final UserProfileRepository userProfileRepository;
    private final UserService userService;

    public CurrentUserSessionHolder(UserProfileRepository userProfileRepository,
                                    UserService userService) {
        this.userProfileRepository = userProfileRepository;
        this.userService = userService;
    }

    @PostConstruct
    public void init() {
        this.currentUser = userService.getCurrentAuthorizedUser();
        this.currentUserProfile = userProfileRepository
                .findByUser(currentUser)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public UserProfile getCurrentUserProfile() {
        return currentUserProfile;
    }


}
