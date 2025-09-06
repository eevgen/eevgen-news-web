package com.eevgen.blog.repository;

import com.eevgen.blog.model.User;
import com.eevgen.blog.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    Optional<UserProfile> findByUser(User user);

    UserProfile findUserProfileByNickname(String nickname);

    boolean existsByNickname(String nickname);

}
