package com.eevgen.blog.repository;

import com.eevgen.blog.model.Post;
import com.eevgen.blog.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    int countByAuthor(User user);

    List<Post> findByAuthor(User user);
}
