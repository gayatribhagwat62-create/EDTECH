package com.edtech.service;

import java.util.List;

import com.edtech.model.Notification;

public class NotificationServiceTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Test Get Notification By ID
        Notification notification = service.getNotificationById(1);

        if (notification != null) {

            System.out.println(
                    "Notification fetched through Service successfully!"
            );

            System.out.println("----------------------------------------");

            System.out.println(
                    "Notification ID: "
                    + notification.getNotificationId()
            );

            System.out.println(
                    "User ID: "
                    + notification.getUserId()
            );

            System.out.println(
                    "Title: "
                    + notification.getTitle()
            );

            System.out.println(
                    "Message: "
                    + notification.getMessage()
            );

            System.out.println(
                    "Notification Type: "
                    + notification.getNotificationType()
            );

            System.out.println(
                    "Read: "
                    + notification.isRead()
            );

            System.out.println(
                    "Created At: "
                    + notification.getCreatedAt()
            );

        } else {

            System.out.println("Notification not found!");
        }

        // Test Get All Notifications
        System.out.println();
        System.out.println("Testing getAllNotifications()...");
        System.out.println("----------------------------------------");

        List<Notification> notifications =
                service.getAllNotifications();

        if (notifications != null && !notifications.isEmpty()) {

            System.out.println(
                    "Total Notifications: "
                    + notifications.size()
            );

            for (Notification n : notifications) {

                System.out.println(
                        n.getNotificationId()
                        + " - User: "
                        + n.getUserId()
                        + " - Title: "
                        + n.getTitle()
                        + " - Type: "
                        + n.getNotificationType()
                        + " - Read: "
                        + n.isRead()
                );
            }

        } else {

            System.out.println("No notifications found!");
        }
    }
}