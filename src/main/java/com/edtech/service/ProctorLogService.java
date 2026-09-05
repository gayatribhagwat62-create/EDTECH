package com.edtech.service;

import java.util.List;

import com.edtech.dao.ProctorLogDAO;
import com.edtech.model.Proctorlog;

public class ProctorLogService {

    private ProctorLogDAO proctorLogDAO;

    public ProctorLogService() {
        proctorLogDAO = new ProctorLogDAO();
    }

    // Create Proctor Log
    public boolean createProctorLog(Proctorlog log) {

        if (log == null) {
            return false;
        }

        if (log.getExamId() <= 0) {
            return false;
        }

        if (log.getStudentId() <= 0) {
            return false;
        }

        if (log.getEventType() == null
                || log.getEventType().trim().isEmpty()) {
            return false;
        }

        if (log.getSeverity() == null
                || log.getSeverity().trim().isEmpty()) {
            return false;
        }

        return proctorLogDAO.createProctorLog(log);
    }

    // Get Proctor Log By ID
    public Proctorlog getProctorLogById(int logId) {

        if (logId <= 0) {
            return null;
        }

        return proctorLogDAO.getProctorLogById(logId);
    }

    // Get All Proctor Logs
    public List<Proctorlog> getAllProctorLogs() {

        return proctorLogDAO.getAllProctorLogs();
    }

    // Get Proctor Logs By Student
    public List<Proctorlog> getProctorLogsByStudent(int studentId) {

        if (studentId <= 0) {
            return null;
        }

        return proctorLogDAO.getProctorLogsByStudent(studentId);
    }

    // Get Proctor Logs By Exam
    public List<Proctorlog> getProctorLogsByExam(int examId) {

        if (examId <= 0) {
            return null;
        }

        return proctorLogDAO.getProctorLogsByExam(examId);
    }

    // Update Proctor Log
    public boolean updateProctorLog(Proctorlog log) {

        if (log == null
                || log.getLogId() <= 0) {
            return false;
        }

        if (log.getEventType() == null
                || log.getEventType().trim().isEmpty()) {
            return false;
        }

        if (log.getSeverity() == null
                || log.getSeverity().trim().isEmpty()) {
            return false;
        }

        return proctorLogDAO.updateProctorLog(log);
    }

    // Delete Proctor Log
    public boolean deleteProctorLog(int logId) {

        if (logId <= 0) {
            return false;
        }

        return proctorLogDAO.deleteProctorLog(logId);
    }
}