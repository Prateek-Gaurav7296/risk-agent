package com.example.riskengine.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "user_device_fingerprint")
public class UserDeviceFingerprint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    private String deviceSignature;

    @Column(columnDefinition = "TEXT")
    private String userAgent;

    private String platform;

    private String screenResolution;

    private String timezone;

    private Timestamp firstSeen;

    private Timestamp lastSeen;

    private Boolean trusted;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getDeviceSignature() { return deviceSignature; }
    public void setDeviceSignature(String deviceSignature) { this.deviceSignature = deviceSignature; }

    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }

    public String getScreenResolution() { return screenResolution; }
    public void setScreenResolution(String screenResolution) { this.screenResolution = screenResolution; }

    public String getTimezone() { return timezone; }
    public void setTimezone(String timezone) { this.timezone = timezone; }

    public Timestamp getFirstSeen() { return firstSeen; }
    public void setFirstSeen(Timestamp firstSeen) { this.firstSeen = firstSeen; }

    public Timestamp getLastSeen() { return lastSeen; }
    public void setLastSeen(Timestamp lastSeen) { this.lastSeen = lastSeen; }

    public Boolean getTrusted() { return trusted; }
    public void setTrusted(Boolean trusted) { this.trusted = trusted; }
}
