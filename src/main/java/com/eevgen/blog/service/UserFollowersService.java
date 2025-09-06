package com.eevgen.blog.service;

import com.eevgen.blog.context.CurrentUserSessionHolder;
import com.eevgen.blog.model.User;
import com.eevgen.blog.model.UserFollower;
import com.eevgen.blog.repository.UserFollowersRepository;
import org.springframework.stereotype.Service;

@Service
public class UserFollowersService {

    private final CurrentUserSessionHolder currentUserSessionHolder;
    private final UserFollowersRepository userFollowersRepository;

    public UserFollowersService(CurrentUserSessionHolder currentUserSessionHolder, UserFollowersRepository userFollowersRepository) {
        this.currentUserSessionHolder = currentUserSessionHolder;
        this.userFollowersRepository = userFollowersRepository;
    }

    public int getNumberOfFollowers(User user) {
        return userFollowersRepository.countByFollowing(user);
    }

    public int getNumberOfFollowing(User user) {
        return userFollowersRepository.countByFollower(user);
    }

    public void follow(User following) {
        User currentUser = this.currentUserSessionHolder.getCurrentUser();

        UserFollower userFollower = new UserFollower();
        userFollower.setFollower(currentUser);
        userFollower.setFollowing(following);

        userFollowersRepository.save(userFollower);
    }

}
