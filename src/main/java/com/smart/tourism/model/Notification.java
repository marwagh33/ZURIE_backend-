package com.smart.tourism.model;

import jakarta.persistence.*;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String title;
    private String message;
    private String notificationDate;
    private Boolean isRead;

    public Notification() {
    }

    public Notification(Long userId, String title, String message, String notificationDate, Boolean isRead) {
        this.userId = userId;
        this.title = title;
        this.message = message;
        this.notificationDate = notificationDate;
        this.isRead = isRead;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getNotificationDate() { return notificationDate; }
    public void setNotificationDate(String notificationDate) { this.notificationDate = notificationDate; }

    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }

}