package com.eevgen.blog.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Entity
@Table(name = "spring_web_blog")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Please enter a title")
    @Column(columnDefinition = "TEXT")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;
    @NotBlank(message = "Please enter an anons")
    @Column(columnDefinition = "TEXT")
    @Size(max = 255, message = "Anons must not exceed 255 characters")
    private String anons;
    @NotBlank(message = "Please enter a description")
    @Column(name = "full_text", columnDefinition = "TEXT")
    private String fullText;
    private int views;
    private LocalDate last_update;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private User author;

    @Column(name="image_url")
    private String imageUrl;

    @Transient
    private MultipartFile imageFile;


    public Post(String title, String anons, String full_text, User author,  String imageUrl) {
        this.title = title;
        this.anons = anons;
        this.fullText = full_text;
        this.author = author;
        this.imageUrl = imageUrl;
    }

    public Post() {

    }

    public void setId(String id) {
        this.id = Long.parseLong(id);
    }

    public MultipartFile getImageFile() {
        return imageFile;
    }

    public void setImageFile(MultipartFile imageFile) {
        this.imageFile = imageFile;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User user) {
        this.author = user;
    }

    public void updateDate() {
        last_update = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public LocalDate getLast_update() {
        return last_update;
    }

    public void setLast_update(LocalDate last_update) {
        this.last_update = last_update;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAnons() {
        return anons;
    }

    public void setAnons(String anons) {
        this.anons = anons;
    }

    public String getFullText() {
        return fullText;
    }

    public void setFullText(String full_text) {
        this.fullText = full_text;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }
}
