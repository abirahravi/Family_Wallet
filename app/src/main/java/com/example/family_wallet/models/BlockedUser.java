package com.example.family_wallet.models;

public class BlockedUser {
    private String id;
    private String userId;
    private String name;
    private String email;
    private String phone;
    private String profileImage;
    private String reason;
    private long blockedAt;

    // Required empty constructor for Firestore
    public BlockedUser() {}

    public BlockedUser(String userId, String name, String email, String phone, String profileImage, String reason) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.profileImage = profileImage;
        this.reason = reason;
        this.blockedAt = System.currentTimeMillis();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public long getBlockedAt() { return blockedAt; }
    public void setBlockedAt(long blockedAt) { this.blockedAt = blockedAt; }
}