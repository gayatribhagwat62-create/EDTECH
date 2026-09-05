package com.edtech.service;

import java.util.List;

import com.edtech.dao.ExamQuestionDAO;
import com.edtech.model.Examquestion;

public class ExamQuestionService {

    private ExamQuestionDAO examQuestionDAO;

    public ExamQuestionService() {
        examQuestionDAO = new ExamQuestionDAO();
    }

    // Create Exam Question
    public boolean createExamQuestion(Examquestion examQuestion) {

        if (examQuestion == null) {
            return false;
        }

        if (examQuestion.getExamId() <= 0) {
            return false;
        }

        if (examQuestion.getQuestionId() <= 0) {
            return false;
        }

        if (examQuestion.getMarks() < 0) {
            return false;
        }

        if (examQuestion.getQuestionOrder() <= 0) {
            return false;
        }

        return examQuestionDAO.createExamQuestion(examQuestion);
    }

    // Get Exam Question By ID
    public Examquestion getExamQuestionById(int examQuestionId) {

        if (examQuestionId <= 0) {
            return null;
        }

        return examQuestionDAO.getExamQuestionById(examQuestionId);
    }

    // Get All Exam Questions
    public List<Examquestion> getAllExamQuestions() {

        return examQuestionDAO.getAllExamQuestions();
    }

    // Get Questions By Exam
    public List<Examquestion> getQuestionsByExam(int examId) {

        if (examId <= 0) {
            return null;
        }

        return examQuestionDAO.getQuestionsByExam(examId);
    }

    // Update Exam Question
    public boolean updateExamQuestion(Examquestion examQuestion) {

        if (examQuestion == null
                || examQuestion.getExamQuestionId() <= 0) {
            return false;
        }

        if (examQuestion.getMarks() < 0) {
            return false;
        }

        if (examQuestion.getQuestionOrder() <= 0) {
            return false;
        }

        return examQuestionDAO.updateExamQuestion(examQuestion);
    }

    // Delete Exam Question
    public boolean deleteExamQuestion(int examQuestionId) {

        if (examQuestionId <= 0) {
            return false;
        }

        return examQuestionDAO.deleteExamQuestion(examQuestionId);
    }
}