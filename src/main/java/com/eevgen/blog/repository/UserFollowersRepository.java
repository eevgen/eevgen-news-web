package com.eevgen.blog.repository;

import com.eevgen.blog.model.User;
import com.eevgen.blog.model.UserFollower;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserFollowersRepository extends JpaRepository<UserFollower, Long> {

    int countByFollowing(User user);

    int countByFollower(User user);

    boolean existsByFollowerAndFollowing(User followerUser, User followingUser);

}
