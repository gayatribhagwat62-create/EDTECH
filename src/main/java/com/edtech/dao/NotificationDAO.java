package com.edtech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.edtech.model.Notification;
import com.edtech.util.DBConnection;

public class NotificationDAO {

    // Create Notification
    public boolean createNotification(Notification notification) {

        String sql = "INSERT INTO notifications "
                + "(user_id, title, message, notification_type, is_read, created_at) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notification.getUserId());
            ps.setString(2, notification.getTitle());
            ps.setString(3, notification.getMessage());
            ps.setString(4, notification.getNotificationType());
            ps.setBoolean(5, notification.isRead());

            if (notification.getCreatedAt() != null
                    && !notification.getCreatedAt().isEmpty()) {

                ps.setTimestamp(
                        6,
                        Timestamp.valueOf(notification.getCreatedAt())
                );

            } else {
                ps.setTimestamp(6, null);
            }

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Notification creation failed");
            e.printStackTrace();

            return false;
        }
    }

    // Get Notification By ID
    public Notification getNotificationById(int notificationId) {

        String sql = "SELECT * FROM notifications "
                + "WHERE notification_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notificationId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractNotification(rs);
            }

        } catch (Exception e) {

            System.out.println("Error fetching notification");
            e.printStackTrace();
        }

        return null;
    }

    // Get All Notifications
    public List<Notification> getAllNotifications() {

        List<Notification> notifications = new ArrayList<>();

        String sql = "SELECT * FROM notifications "
                + "ORDER BY notification_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                notifications.add(extractNotification(rs));
            }

        } catch (Exception e) {

            System.out.println("Error fetching notifications");
            e.printStackTrace();
        }

        return notifications;
    }

    // Get Notifications By User
    public List<Notification> getNotificationsByUser(int userId) {

        List<Notification> notifications = new ArrayList<>();

        String sql = "SELECT * FROM notifications "
                + "WHERE user_id = ? "
                + "ORDER BY notification_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                notifications.add(extractNotification(rs));
            }

        } catch (Exception e) {

            System.out.println("Error fetching user notifications");
            e.printStackTrace();
        }

        return notifications;
    }

    // Update Notification
    public boolean updateNotification(Notification notification) {

        String sql = "UPDATE notifications SET "
                + "title = ?, "
                + "message = ?, "
                + "notification_type = ?, "
                + "is_read = ? "
                + "WHERE notification_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, notification.getTitle());
            ps.setString(2, notification.getMessage());
            ps.setString(3, notification.getNotificationType());
            ps.setBoolean(4, notification.isRead());
            ps.setInt(5, notification.getNotificationId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Notification update failed");
            e.printStackTrace();

            return false;
        }
    }

    // Mark Notification As Read
    public boolean markAsRead(int notificationId) {

        String sql = "UPDATE notifications SET "
                + "is_read = true "
                + "WHERE notification_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notificationId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Mark notification as read failed");
            e.printStackTrace();

            return false;
        }
    }

    // Delete Notification
    public boolean deleteNotification(int notificationId) {

        String sql = "DELETE FROM notifications "
                + "WHERE notification_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notificationId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Notification deletion failed");
            e.printStackTrace();

            return false;
        }
    }

    // Convert ResultSet to Notification object
    private Notification extractNotification(ResultSet rs)
            throws Exception {

        Notification notification = new Notification();

        notification.setNotificationId(
                rs.getInt("notification_id")
        );

        notification.setUserId(
                rs.getInt("user_id")
        );

        notification.setTitle(
                rs.getString("title")
        );

        notification.setMessage(
                rs.getString("message")
        );

        notification.setNotificationType(
                rs.getString("notification_type")
        );

        notification.setRead(
                rs.getBoolean("is_read")
        );

        Timestamp timestamp =
                rs.getTimestamp("created_at");

        if (timestamp != null) {
            notification.setCreatedAt(
                    timestamp.toString()
            );
        }

        return notification;
    }
}