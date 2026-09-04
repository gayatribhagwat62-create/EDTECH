package com.edtech.service;

import java.util.List;

import com.edtech.dao.ExamDAO;
import com.edtech.model.Exam;

public class ExamService {

    private ExamDAO examDAO;

    public ExamService() {
        examDAO = new ExamDAO();
    }

    // Create Exam
    public boolean createExam(Exam exam) {

        if (exam == null) {
            return false;
        }

        if (exam.getTitle() == null || exam.getTitle().trim().isEmpty()) {
            return false;
        }

        if (exam.getDurationMinutes() <= 0) {
            return false;
        }

        if (exam.getTotalQuestions() <= 0) {
            return false;
        }

        if (exam.getTotalMarks() <= 0) {
            return false;
        }

        if (exam.getPassingMarks() < 0 ||
            exam.getPassingMarks() > exam.getTotalMarks()) {
            return false;
        }

        return examDAO.createExam(exam);
    }

    // Get Exam By ID
    public Exam getExamById(int examId) {

        if (examId <= 0) {
            return null;
        }

        return examDAO.getExamById(examId);
    }

    // Get All Exams
    public List<Exam> getAllExams() {

        return examDAO.getAllExams();
    }

    // Get Exams By Creator
    public List<Exam> getExamsByCreator(int creatorId) {

        if (creatorId <= 0) {
            return null;
        }

        return examDAO.getExamsByCreator(creatorId);
    }

    // Update Exam
    public boolean updateExam(Exam exam) {

        if (exam == null || exam.getExamId() <= 0) {
            return false;
        }

        if (exam.getTitle() == null ||
            exam.getTitle().trim().isEmpty()) {
            return false;
        }

        return examDAO.updateExam(exam);
    }

    // Update Exam Status
    public boolean updateExamStatus(int examId, String status) {

        if (examId <= 0) {
            return false;
        }

        if (status == null || status.trim().isEmpty()) {
            return false;
        }

        return examDAO.updateExamStatus(examId, status);
    }

    // Delete Exam
    public boolean deleteExam(int examId) {

        if (examId <= 0) {
            return false;
        }

        return examDAO.deleteExam(examId);
    }
}