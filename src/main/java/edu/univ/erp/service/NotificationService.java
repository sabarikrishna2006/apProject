package edu.univ.erp.service;

import edu.univ.erp.database.NotificationDAO;
import edu.univ.erp.domain.Notification;
import java.util.List;

public class NotificationService {

    private final NotificationDAO dao;

    public NotificationService() {
        this.dao = new NotificationDAO();
    }

    public boolean sendNotification(String title, String message, String recipientType, String createdBy) {
        Notification notification = new Notification(title, message, recipientType, createdBy);
        return dao.createNotification(notification);
    }

    public List<Notification> getNotificationsFor(String userRole) {
        return dao.getNotificationsFor(userRole);
    }

    public List<Notification> getAllNotifications() {
        return dao.getAllNotifications();
    }
}
