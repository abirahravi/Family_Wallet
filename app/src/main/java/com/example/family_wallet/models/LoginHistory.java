package com.example.family_wallet.models;

public class LoginHistory {
    private String id;
    private String deviceModel;
    private String deviceBrand;
    private String androidVersion;
    private String location;
    private String loginMethod;
    private boolean success;
    private long timestamp;

    // Required empty constructor for Firestore
    public LoginHistory() {}

    public LoginHistory(String deviceModel, String deviceBrand, String androidVersion,
                        String location, String loginMethod, boolean success) {
        this.deviceModel = deviceModel;
        this.deviceBrand = deviceBrand;
        this.androidVersion = androidVersion;
        this.location = location;
        this.loginMethod = loginMethod;
        this.success = success;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDeviceModel() { return deviceModel; }
    public void setDeviceModel(String deviceModel) { this.deviceModel = deviceModel; }

    public String getDeviceBrand() { return deviceBrand; }
    public void setDeviceBrand(String deviceBrand) { this.deviceBrand = deviceBrand; }

    public String getAndroidVersion() { return androidVersion; }
    public void setAndroidVersion(String androidVersion) { this.androidVersion = androidVersion; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getLoginMethod() { return loginMethod; }
    public void setLoginMethod(String loginMethod) { this.loginMethod = loginMethod; }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}