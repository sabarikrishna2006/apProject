package edu.univ.erp.domain;

import java.sql.Timestamp;

public class Notification {
    private int id;
    private String title;
    private String message;
    private String recipientType; // "ALL", "STUDENT", "INSTRUCTOR"
    private Timestamp createdAt;
    private String createdBy;

    public Notification() {
    }

    public Notification(int id, String title, String message, String recipientType, Timestamp createdAt,
            String createdBy) {
        this.id = id;
        this.title = title;
        this.message = message;
        this.recipientType = recipientType;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
    }

    public Notification(String title, String message, String recipientType, String createdBy) {
        this.title = title;
        this.message = message;
        this.recipientType = recipientType;
        this.createdBy = createdBy;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRecipientType() {
        return recipientType;
    }

    public void setRecipientType(String recipientType) {
        this.recipientType = recipientType;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}
