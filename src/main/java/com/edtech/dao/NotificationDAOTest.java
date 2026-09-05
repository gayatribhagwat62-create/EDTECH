package com.edtech.dao;

import java.util.List;

import com.edtech.model.Notification;

public class NotificationDAOTest {

    public static void main(String[] args) {

        NotificationDAO notificationDAO = new NotificationDAO();

        // Test Create Notification
        Notification notification = new Notification();

        notification.setUserId(1);
        notification.setTitle("Exam Reminder");
        notification.setMessage("Your Advanced Java exam is starting soon.");
        notification.setNotificationType("EXAM");
        notification.setRead(false);
        notification.setCreatedAt("2026-08-28 11:00:00");

        boolean created =
                notificationDAO.createNotification(notification);

        if (created) {
            System.out.println("Notification created successfully!");
        } else {
            System.out.println("Notification creation failed!");
        }

        // Test Get All Notifications
        System.out.println();
        System.out.println("Testing getAllNotifications()...");
        System.out.println("----------------------------------------");

        List<Notification> notifications =
                notificationDAO.getAllNotifications();

        if (notifications != null && !notifications.isEmpty()) {

            System.out.println(
                    "Total Notifications: " + notifications.size()
            );

            for (Notification n : notifications) {

                System.out.println(
                        "Notification ID: "
                        + n.getNotificationId()
                        + " | User ID: "
                        + n.getUserId()
                        + " | Title: "
                        + n.getTitle()
                        + " | Type: "
                        + n.getNotificationType()
                        + " | Read: "
                        + n.isRead()
                );
            }

        } else {

            System.out.println("No notifications found!");
        }
    }
}