package com.eevgen.blog.service;

import com.eevgen.blog.context.CurrentUserSessionHolder;
import com.eevgen.blog.model.Post;
import com.eevgen.blog.model.User;
import com.eevgen.blog.model.UserProfile;
import com.eevgen.blog.repository.PostRepository;
import com.eevgen.blog.repository.UserProfileRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;
import java.util.Random;

@Service
public class UserProfileService {

    private final CurrentUserSessionHolder currentUserSessionHolder;
    private final UserProfileRepository userProfileRepository;
    private final PostRepository postRepository;
    private final UserFollowersService userFollowersService;

    public UserProfileService(CurrentUserSessionHolder currentUserSessionHolder, UserProfileRepository userProfileRepository, PostRepository postRepository, UserFollowersService userFollowersService) {
        this.currentUserSessionHolder = currentUserSessionHolder;
        this.userProfileRepository = userProfileRepository;
        this.postRepository = postRepository;
        this.userFollowersService = userFollowersService;
    }

    public String generateStartUsername() {
        return "user" + (new Random()).nextInt(100000000, 999999999);
    }

    public String showProfile(Model model, String nickname) {

        UserProfile userProfile;
        User user;
        boolean canEdit;
        List<Post> posts;

        if (nickname.equals("me")) {
            userProfile = currentUserSessionHolder.getCurrentUserProfile();
            user = currentUserSessionHolder.getCurrentUser();
            canEdit = true;
            posts = postRepository.findByAuthor(user);
        } else {
            userProfile = userProfileRepository.findUserProfileByNickname(nickname);
            user = userProfile.getUser();
            canEdit = false;
            posts = postRepository.findByAuthor(user);
        }


        if(userProfile.getFullName() != null) {
            model.addAttribute("full_name", userProfile.getFullName());
            model.addAttribute("bio", userProfile.getBio());
        }
        model.addAttribute("nickname",  "@" + userProfile.getNickname());
        model.addAttribute(("articlesNumber"), postRepository.countByAuthor(user));
        model.addAttribute("followersNumber", userFollowersService.getNumberOfFollowers(user));
        model.addAttribute("followingNumber", userFollowersService.getNumberOfFollowing(user));
        model.addAttribute("canEdit", canEdit);
        model.addAttribute("posts", posts);
        model.addAttribute("imageUrl", userProfile.getImageUrl());

        return "profile";
    }

    public UserProfile findUserProfile(User user) {
        return userProfileRepository
                .findByUser(user)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

}
