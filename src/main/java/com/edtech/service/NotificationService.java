package com.edtech.service;

import java.util.List;

import com.edtech.dao.NotificationDAO;
import com.edtech.model.Notification;

public class NotificationService {

    private NotificationDAO notificationDAO;

    public NotificationService() {
        notificationDAO = new NotificationDAO();
    }

    // Create Notification
    public boolean createNotification(Notification notification) {

        if (notification == null) {
            return false;
        }

        if (notification.getUserId() <= 0) {
            return false;
        }

        if (notification.getTitle() == null
                || notification.getTitle().trim().isEmpty()) {
            return false;
        }

        if (notification.getMessage() == null
                || notification.getMessage().trim().isEmpty()) {
            return false;
        }

        if (notification.getNotificationType() == null
                || notification.getNotificationType().trim().isEmpty()) {
            return false;
        }

        return notificationDAO.createNotification(notification);
    }

    // Get Notification By ID
    public Notification getNotificationById(int notificationId) {

        if (notificationId <= 0) {
            return null;
        }

        return notificationDAO.getNotificationById(notificationId);
    }

    // Get All Notifications
    public List<Notification> getAllNotifications() {

        return notificationDAO.getAllNotifications();
    }

    // Get Notifications By User
    public List<Notification> getNotificationsByUser(int userId) {

        if (userId <= 0) {
            return null;
        }

        return notificationDAO.getNotificationsByUser(userId);
    }

    // Update Notification
    public boolean updateNotification(Notification notification) {

        if (notification == null
                || notification.getNotificationId() <= 0) {
            return false;
        }

        if (notification.getTitle() == null
                || notification.getTitle().trim().isEmpty()) {
            return false;
        }

        if (notification.getMessage() == null
                || notification.getMessage().trim().isEmpty()) {
            return false;
        }

        if (notification.getNotificationType() == null
                || notification.getNotificationType().trim().isEmpty()) {
            return false;
        }

        return notificationDAO.updateNotification(notification);
    }

    // Mark Notification As Read
    public boolean markAsRead(int notificationId) {

        if (notificationId <= 0) {
            return false;
        }

        return notificationDAO.markAsRead(notificationId);
    }

    // Delete Notification
    public boolean deleteNotification(int notificationId) {

        if (notificationId <= 0) {
            return false;
        }

        return notificationDAO.deleteNotification(notificationId);
    }
}