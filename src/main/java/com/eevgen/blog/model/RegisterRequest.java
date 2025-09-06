package com.eevgen.blog.model;

import com.eevgen.blog.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="register_requests")
public class RegisterRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Please enter email")
    @Email(message = "This field must contain email")
    private String email;

    @NotBlank(message = "Please enter password")
    private String password;
    @NotNull(message = "Please select a role")
    @Enumerated(EnumType.STRING)
    private Role role;
    @Column(name = "verification_code")
    private String verificationCode;

    public RegisterRequest() {
    }

    public String getConfirmationCode() {
        return verificationCode;
    }

    public void setConfirmationCode(String confirmationCode) {
        this.verificationCode = confirmationCode;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
