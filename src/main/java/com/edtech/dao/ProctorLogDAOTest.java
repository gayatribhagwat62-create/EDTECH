package com.edtech.dao;

import java.util.List;

import com.edtech.model.Proctorlog;

public class ProctorLogDAOTest {

    public static void main(String[] args) {

        ProctorLogDAO proctorLogDAO = new ProctorLogDAO();

        // Test Create Proctor Log
        Proctorlog log = new Proctorlog();

        log.setExamId(1);
        log.setStudentId(1);
        log.setEventType("TAB_SWITCH");
        log.setEventDescription("Student switched browser tab");
        log.setSeverity("MEDIUM");
        log.setEventTime("2026-08-28 10:30:00");
        log.setIpAddress("127.0.0.1");
        log.setUserAgent("Chrome");
        log.setReviewed(false);

        boolean created = proctorLogDAO.createProctorLog(log);

        if (created) {
            System.out.println("Proctor Log created successfully!");
        } else {
            System.out.println("Proctor Log creation failed!");
        }

        // Test Get All Proctor Logs
        System.out.println();
        System.out.println("Testing getAllProctorLogs()...");
        System.out.println("----------------------------------------");

        List<Proctorlog> logs = proctorLogDAO.getAllProctorLogs();

        if (logs != null && !logs.isEmpty()) {

            System.out.println("Total Proctor Logs: " + logs.size());

            for (Proctorlog l : logs) {

                System.out.println(
                        "Log ID: " + l.getLogId()
                        + " | Exam ID: " + l.getExamId()
                        + " | Student ID: " + l.getStudentId()
                        + " | Event: " + l.getEventType()
                        + " | Severity: " + l.getSeverity()
                        + " | Reviewed: " + l.isReviewed()
                );
            }

        } else {

            System.out.println("No proctor logs found!");
        }
    }
}