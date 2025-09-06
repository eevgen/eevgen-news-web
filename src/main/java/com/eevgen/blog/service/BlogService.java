package com.eevgen.blog.service;

import com.eevgen.blog.context.CurrentUserSessionHolder;
import com.eevgen.blog.model.Post;
import com.eevgen.blog.model.User;
import com.eevgen.blog.repository.PostRepository;
import com.eevgen.blog.repository.UserFollowersRepository;
import com.eevgen.blog.repository.UserRepository;
import com.eevgen.blog.service.s3.S3Service;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class BlogService {

    private final PostRepository postRepository;
    private final CurrentUserSessionHolder currentUserSessionHolder;
    private final UserProfileService userProfileService;
    private final UserFollowersService userFollowersService;
    private final UserRepository userRepository;
    private final UserFollowersRepository userFollowersRepository;
    private final S3Service s3Service;


    public BlogService(PostRepository postRepository,
                       CurrentUserSessionHolder currentUserSessionHolder,
                       UserProfileService userProfileService,
                       UserFollowersService userFollowersService, UserRepository userRepository, UserFollowersRepository userFollowersRepository, S3Service s3Service) {
        this.postRepository = postRepository;
        this.currentUserSessionHolder = currentUserSessionHolder;
        this.userProfileService = userProfileService;
        this.userFollowersService = userFollowersService;
        this.userRepository = userRepository;
        this.userFollowersRepository = userFollowersRepository;
        this.s3Service = s3Service;
    }

    public void showAllPosts(Model model) {
        List<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);
    }

    @Transactional
    public void submitBlogPost(Post post) {

        User user = currentUserSessionHolder.getCurrentUser();
        post.setAuthor(user);

        String url;
        try {
            url = s3Service.uploadFile(post.getImageFile(), "posts", false);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file");
        }

        post.setImageUrl(url);
        post.updateDate();
        postRepository.save(post);
    }

    public String showDetails(Long id, Model model) {
        Post post = getPostOrNull(id);
        if (post == null) return "redirect:/blog";

        boolean canEdit = currentUserSessionHolder.getCurrentUser()
                .getId().equals(post.getAuthor().getId());

        boolean isFollowing = userFollowersRepository.existsByFollowerAndFollowing(
                currentUserSessionHolder.getCurrentUser(), post.getAuthor());

        model.addAttribute("title", post.getTitle());
        model.addAttribute("anons", post.getAnons());
        model.addAttribute("full_text", post.getFullText());
        model.addAttribute("canEdit", canEdit);
        model.addAttribute("nickname",
                userProfileService.findUserProfile(post.getAuthor()).getNickname());
        model.addAttribute("followersNumber",
                userFollowersService.getNumberOfFollowers(post.getAuthor()));
        model.addAttribute("articlesNumber", getNumberOfArticles(post.getAuthor()));
        model.addAttribute("isFollowing", isFollowing);
        model.addAttribute("imageFile",
                userProfileService.findUserProfile(post.getAuthor()).getImageUrl());
        model.addAttribute("postImage", post.getImageUrl());

        addView(post);

        return "post_details";
    }

    public void addView(Post post) {
        post.setViews(post.getViews() + 1);
        postRepository.save(post);
    }

    public String preparePostForEdit(Long id, Model model) {
        Post post = getPostOrNull(id);
        if (post == null) return "redirect:/blog";

        model.addAttribute("post", post);

        return "redact_post";
    }

    public void followUser(Long id) {
        Optional<Post> currentPostOpt = postRepository.findById(id);
        if (currentPostOpt.isEmpty()) {
            throw new RuntimeException("Post was not found by id in the link");
        }
        Post currentPost = currentPostOpt.get();

        userFollowersService.follow(currentPost.getAuthor());
    }

    @Transactional
    public String editPost(Long id, Post editedPost,
                           BindingResult bindingResult,
                           Model model) {

        if ((editedPost.getImageFile() == null || editedPost.getImageFile().isEmpty())
                && (editedPost.getImageUrl() == null || editedPost.getImageUrl().isEmpty())) {
            bindingResult.rejectValue("imageFile", "MultipartNotEmpty", "Please select an image file");
            return "redact_post";
        }

        if(editedPost.getAnons().length() >= 255) {
            bindingResult.rejectValue("imageFile", "MultipartNotEmpty", "Please select an image file");
            return "redact_post";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("post", editedPost);
            return "redact_post";
        }

        Post post = getPostOrNull(id);
        if (post == null) return "redirect:/blog";

        post.setTitle(editedPost.getTitle());
        post.setAnons(editedPost.getAnons());
        post.setFullText(editedPost.getFullText());
        post.updateDate();

        if(editedPost.getImageFile() != null && !editedPost.getImageFile().isEmpty()) {
            if(post.getImageUrl() != null && !post.getImageUrl().isEmpty()) {
                s3Service.deleteFile(s3Service.getKeyFromPublicUrl(post.getImageUrl()));
            }

            try {
                post.setImageUrl(s3Service.uploadFile(editedPost.getImageFile(), "posts", false));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


        postRepository.save(post);

        return "redirect:/blog/" + id;
    }

    private int getNumberOfArticles(User user) {
        return postRepository.countByAuthor(user);
    }

    private Post getPostOrNull(Long id) {
        return postRepository.findById(id).orElse(null);
    }
}
