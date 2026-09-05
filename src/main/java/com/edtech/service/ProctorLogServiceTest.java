package com.edtech.service;

import java.util.List;

import com.edtech.model.Proctorlog;

public class ProctorLogServiceTest {

    public static void main(String[] args) {

        ProctorLogService service = new ProctorLogService();

        // Test Get Proctor Log By ID
        Proctorlog log = service.getProctorLogById(1);

        if (log != null) {

            System.out.println(
                    "Proctor Log fetched through Service successfully!"
            );

            System.out.println("----------------------------------------");

            System.out.println("Log ID: " + log.getLogId());
            System.out.println("Exam ID: " + log.getExamId());
            System.out.println("Student ID: " + log.getStudentId());
            System.out.println("Event Type: " + log.getEventType());
            System.out.println(
                    "Event Description: " + log.getEventDescription()
            );
            System.out.println("Severity: " + log.getSeverity());
            System.out.println("Event Time: " + log.getEventTime());
            System.out.println("IP Address: " + log.getIpAddress());
            System.out.println("User Agent: " + log.getUserAgent());
            System.out.println("Reviewed: " + log.isReviewed());

        } else {

            System.out.println("Proctor Log not found!");
        }

        // Test Get All Proctor Logs
        System.out.println();
        System.out.println("Testing getAllProctorLogs()...");
        System.out.println("----------------------------------------");

        List<Proctorlog> logs = service.getAllProctorLogs();

        if (logs != null && !logs.isEmpty()) {

            System.out.println(
                    "Total Proctor Logs: " + logs.size()
            );

            for (Proctorlog l : logs) {

                System.out.println(
                        l.getLogId()
                        + " - Student: " + l.getStudentId()
                        + " - Exam: " + l.getExamId()
                        + " - Event: " + l.getEventType()
                        + " - Severity: " + l.getSeverity()
                );
            }

        } else {

            System.out.println("No proctor logs found!");
        }
    }
}