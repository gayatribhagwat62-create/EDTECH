package com.edtech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.edtech.model.Proctorlog;
import com.edtech.util.DBConnection;

public class ProctorLogDAO {

    // Create Proctor Log
    public boolean createProctorLog(Proctorlog log) {

        String sql = "INSERT INTO proctor_logs "
                + "(exam_id, student_id, event_type, event_description, "
                + "severity, event_time, ip_address, user_agent, reviewed) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, log.getExamId());
            ps.setInt(2, log.getStudentId());
            ps.setString(3, log.getEventType());
            ps.setString(4, log.getEventDescription());
            ps.setString(5, log.getSeverity());

            // String to Timestamp
            if (log.getEventTime() != null
                    && !log.getEventTime().isEmpty()) {

                ps.setTimestamp(
                        6,
                        Timestamp.valueOf(log.getEventTime())
                );

            } else {
                ps.setTimestamp(6, null);
            }

            ps.setString(7, log.getIpAddress());
            ps.setString(8, log.getUserAgent());
            ps.setBoolean(9, log.isReviewed());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Proctor Log creation failed");
            e.printStackTrace();

            return false;
        }
    }

    // Get Proctor Log By ID
    public Proctorlog getProctorLogById(int logId) {

        String sql = "SELECT * FROM proctor_logs "
                + "WHERE log_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, logId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractProctorLog(rs);
            }

        } catch (Exception e) {

            System.out.println("Error fetching proctor log");
            e.printStackTrace();
        }

        return null;
    }

    // Get All Proctor Logs
    public List<Proctorlog> getAllProctorLogs() {

        List<Proctorlog> logs = new ArrayList<>();

        String sql = "SELECT * FROM proctor_logs "
                + "ORDER BY log_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                logs.add(extractProctorLog(rs));
            }

        } catch (Exception e) {

            System.out.println("Error fetching proctor logs");
            e.printStackTrace();
        }

        return logs;
    }

    // Get Proctor Logs By Student
    public List<Proctorlog> getProctorLogsByStudent(int studentId) {

        List<Proctorlog> logs = new ArrayList<>();

        String sql = "SELECT * FROM proctor_logs "
                + "WHERE student_id = ? "
                + "ORDER BY log_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                logs.add(extractProctorLog(rs));
            }

        } catch (Exception e) {

            System.out.println(
                    "Error fetching student proctor logs"
            );

            e.printStackTrace();
        }

        return logs;
    }

    // Get Proctor Logs By Exam
    public List<Proctorlog> getProctorLogsByExam(int examId) {

        List<Proctorlog> logs = new ArrayList<>();

        String sql = "SELECT * FROM proctor_logs "
                + "WHERE exam_id = ? "
                + "ORDER BY log_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                logs.add(extractProctorLog(rs));
            }

        } catch (Exception e) {

            System.out.println(
                    "Error fetching exam proctor logs"
            );

            e.printStackTrace();
        }

        return logs;
    }

    // Update Proctor Log
    public boolean updateProctorLog(Proctorlog log) {

        String sql = "UPDATE proctor_logs SET "
                + "event_type = ?, "
                + "event_description = ?, "
                + "severity = ?, "
                + "event_time = ?, "
                + "ip_address = ?, "
                + "user_agent = ?, "
                + "reviewed = ? "
                + "WHERE log_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, log.getEventType());
            ps.setString(2, log.getEventDescription());
            ps.setString(3, log.getSeverity());

            // String to Timestamp
            if (log.getEventTime() != null
                    && !log.getEventTime().isEmpty()) {

                ps.setTimestamp(
                        4,
                        Timestamp.valueOf(log.getEventTime())
                );

            } else {
                ps.setTimestamp(4, null);
            }

            ps.setString(5, log.getIpAddress());
            ps.setString(6, log.getUserAgent());
            ps.setBoolean(7, log.isReviewed());
            ps.setInt(8, log.getLogId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Proctor Log update failed");
            e.printStackTrace();

            return false;
        }
    }

    // Delete Proctor Log
    public boolean deleteProctorLog(int logId) {

        String sql = "DELETE FROM proctor_logs "
                + "WHERE log_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, logId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Proctor Log deletion failed");
            e.printStackTrace();

            return false;
        }
    }

    // Convert ResultSet to Proctorlog object
    private Proctorlog extractProctorLog(ResultSet rs)
            throws Exception {

        Proctorlog log = new Proctorlog();

        log.setLogId(
                rs.getInt("log_id")
        );

        log.setExamId(
                rs.getInt("exam_id")
        );

        log.setStudentId(
                rs.getInt("student_id")
        );

        log.setEventType(
                rs.getString("event_type")
        );

        log.setEventDescription(
                rs.getString("event_description")
        );

        log.setSeverity(
                rs.getString("severity")
        );

        // Timestamp to String
        Timestamp timestamp =
                rs.getTimestamp("event_time");

        if (timestamp != null) {

            log.setEventTime(
                    timestamp.toString()
            );
        }

        log.setIpAddress(
                rs.getString("ip_address")
        );

        log.setUserAgent(
                rs.getString("user_agent")
        );

        log.setReviewed(
                rs.getBoolean("reviewed")
        );

        return log;
    }
}