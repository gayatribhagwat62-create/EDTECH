package com.edtech.service;

import java.util.List;

import com.edtech.dao.QuestionDAO;
import com.edtech.model.Question;

public class QuestionService {

    private QuestionDAO questionDAO;

    public QuestionService() {
        questionDAO = new QuestionDAO();
    }

    // Create Question
    public boolean createQuestion(Question question) {

        if (question == null) {
            return false;
        }

        if (question.getQuestionText() == null
                || question.getQuestionText().trim().isEmpty()) {
            return false;
        }

        if (question.getQuestionType() == null
                || question.getQuestionType().trim().isEmpty()) {
            return false;
        }

        if (question.getMarks() <= 0) {
            return false;
        }

        return questionDAO.createQuestion(question);
    }

    // Get Question By ID
    public Question getQuestionById(int questionId) {

        if (questionId <= 0) {
            return null;
        }

        return questionDAO.getQuestionById(questionId);
    }

    // Get All Questions
    public List<Question> getAllQuestions() {

        return questionDAO.getAllQuestions();
    }

    // Update Question
    public boolean updateQuestion(Question question) {

        if (question == null || question.getQuestionId() <= 0) {
            return false;
        }

        if (question.getQuestionText() == null
                || question.getQuestionText().trim().isEmpty()) {
            return false;
        }

        return questionDAO.updateQuestion(question);
    }

    // Update Question Status
    public boolean updateQuestionStatus(int questionId, String status) {

        if (questionId <= 0) {
            return false;
        }

        if (status == null || status.trim().isEmpty()) {
            return false;
        }

        return questionDAO.updateQuestionStatus(questionId, status);
    }

    // Delete Question
    public boolean deleteQuestion(int questionId) {

        if (questionId <= 0) {
            return false;
        }

        return questionDAO.deleteQuestion(questionId);
    }
}