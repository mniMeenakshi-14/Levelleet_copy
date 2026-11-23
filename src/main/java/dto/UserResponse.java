package com.levelleet.levelleet_backend.dto;

import java.time.LocalDateTime;

public class UserResponse {

    private Long userId;
    private String username;
    private String email;
    private String displayName;
    private LocalDateTime createdAt;
    private Boolean isActive;

    public UserResponse() {
    }

    public UserResponse(Long userId, String username, String email,
            String displayName, LocalDateTime createdAt,
            Boolean isActive) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.displayName = displayName;
        this.createdAt = createdAt;
        this.isActive = isActive;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getDisplayName() {
        return displayName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Boolean getIsActive() {
        return isActive;
    }
}
