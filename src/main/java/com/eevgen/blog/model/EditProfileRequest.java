    package com.eevgen.blog.model;

    import jakarta.validation.constraints.NotBlank;
    import jakarta.validation.constraints.Size;
    import org.springframework.web.multipart.MultipartFile;

    public class EditProfileRequest {

        @NotBlank(message = "Please enter full name")
        @Size(max = 255, message = "Full name must not exceed 255 characters")
        private String fullName;
        @NotBlank(message = "Please enter nickname")
        @Size(max = 255, message = "Nickname must not exceed 255 characters")
        private String nickname;
        @NotBlank(message = "Please enter bio")
        private String bio;

        private String imageUrl;

        private MultipartFile imageFile;

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }


        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getBio() {
            return bio;
        }

        public void setBio(String bio) {
            this.bio = bio;
        }

        public MultipartFile getImageFile() {
            return imageFile;
        }

        public void setImageFile(MultipartFile imageFile) {
            this.imageFile = imageFile;
        }

    }
