package com.rithik.airesumeanalyser.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.rithik.airesumeanalyser.Entity.BaseEntity;
import com.rithik.airesumeanalyser.Enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class User extends BaseEntity {

    @NotBlank
    @Size(max = 100)
    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @NotBlank
    @Email
    @Size(max = 100)
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotBlank
    @Column(nullable = false, length = 255)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Builder.Default
    @Column(name = "is_verified", nullable = false)
    private boolean verified = false;

    @Builder.Default
    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    @Builder.Default
    @Column(name = "account_non_expired", nullable = false)
    private boolean accountNonExpired = true;

    @Builder.Default
    @Column(name = "account_non_locked", nullable = false)
    private boolean accountNonLocked = true;

    @Builder.Default
    @Column(name = "credentials_non_expired", nullable = false)
    private boolean credentialsNonExpired = true;

    @Column(name = "profile_picture", length = 255)
    private String profilePicture;

    @Builder.Default
    @JsonManagedReference
    @OneToMany(
            mappedBy = "user",
            fetch = FetchType.LAZY,
            cascade = CascadeType.REMOVE,
            orphanRemoval = true
    )
    private List<Resume> resumes = new ArrayList<>();

    @Builder.Default
    @OneToMany(
            mappedBy = "user",
            fetch = FetchType.LAZY,
            cascade = CascadeType.REMOVE,
            orphanRemoval = true
    )
    private List<JobDescription> jobDescriptions = new ArrayList<>();

    public static User create(
            String fullName,
            String email,
            String encodedPassword,
            Role role
    ) {
        return User.builder()
                .fullName(fullName)
                .email(email)
                .password(encodedPassword)
                .role(role)
                .verified(false)
                .enabled(true)
                .accountNonExpired(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .build();
    }

    // -------------------------
    // Business Methods
    // -------------------------
    public void updateDetails(String fullName, String email, Role role) {
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }

    public void verifyEmail() {
        this.verified = true;
    }

    public void disable() {
        this.enabled = false;
    }

    public void enable() {
        this.enabled = true;
    }

    public void lock() {
        this.accountNonLocked = false;
    }

    public void unlock() {
        this.accountNonLocked = true;
    }

    public void updateProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }

    // -------------------------
    // Relationship Helpers
    // -------------------------

    public void addResume(Resume resume) {
        if (resume == null || resumes.contains(resume)) {
            return;
        }
        resumes.add(resume);
        resume.assignUser(this);
    }

    public void removeResume(Resume resume) {
        resumes.remove(resume);
        resume.removeUser();
    }

    public void addJobDescription(JobDescription jobDescription) {
        jobDescriptions.add(jobDescription);
        jobDescription.assignUser(this);
    }

    public void removeJobDescription(JobDescription jobDescription) {
        jobDescriptions.remove(jobDescription);
        jobDescription.removeUser();
    }
}