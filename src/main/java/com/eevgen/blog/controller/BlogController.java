package com.eevgen.blog.controller;

import com.eevgen.blog.model.Post;
import com.eevgen.blog.service.BlogService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @GetMapping("/blog")
    public String blog(Model model) {
        blogService.showAllPosts(model);
        return "blog";
    }

    @GetMapping("/blog/add")
    public String addBlog(Model model) {
        model.addAttribute("post", new Post());
        return "add_post";
    }

    @PostMapping("/blog/add")
    public String submitBlogPost(@Valid @ModelAttribute("post") Post post,
                                 BindingResult bindingResult, Model model) {
        if(post.getImageFile() == null || post.getImageFile().isEmpty())
            bindingResult.rejectValue("imageFile", "MultipartNotEmpty", "Please select an image file");

        if (bindingResult.hasErrors()) {
            model.addAttribute("post", post);
            return "add_post";
        }

        blogService.submitBlogPost(post);
        return "redirect:/blog";
    }



    @GetMapping("/blog/{id}")
    public String deleteBlogPost(@PathVariable Long id, Model model) {
        return blogService.showDetails(id, model);
    }

    @PostMapping("/blog/{id}/edit")
    public String redactBlogPost(@PathVariable Long id, Model model) {
        model.addAttribute("id", id);
        return "redirect:/blog/" + id + "/redact";
    }

    @GetMapping("/blog/{id}/redact")
    public String preparePostForEdit(@PathVariable Long id, Model model) {
        return blogService.preparePostForEdit(id, model);
    }

    @PostMapping("/blog/{id}/redact")
    public String editPost(@PathVariable Long id,
                           @Valid @ModelAttribute("post") Post post,
                           BindingResult bindingResult,
                           Model model) {

        return blogService.editPost(id, post, bindingResult, model);
    }

    @PostMapping("/blog/{id}/follow")
    public String editPost(@PathVariable Long id) {
        blogService.followUser(id);

        return "redirect:/blog/" + id;
    }

}
