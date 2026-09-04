package com.edtech.service;

import java.util.List;

import com.edtech.dao.ResponseDAO;
import com.edtech.model.Response;

public class ResponseService {

    private ResponseDAO responseDAO;

    public ResponseService() {
        responseDAO = new ResponseDAO();
    }

    // Create Response
    public boolean createResponse(Response response) {

        if (response == null) {
            return false;
        }

        if (response.getStudentId() <= 0) {
            return false;
        }

        if (response.getQuestionId() <= 0) {
            return false;
        }

        if (response.getExamId() <= 0) {
            return false;
        }

        if (response.getSelectedAnswer() == null
                || response.getSelectedAnswer().trim().isEmpty()) {
            return false;
        }

        if (response.getMarksObtained() < 0) {
            return false;
        }

        if (response.getTimeTakenSeconds() < 0) {
            return false;
        }

        return responseDAO.createResponse(response);
    }

    // Get Response By ID
    public Response getResponseById(int responseId) {

        if (responseId <= 0) {
            return null;
        }

        return responseDAO.getResponseById(responseId);
    }

    // Get All Responses
    public List<Response> getAllResponses() {

        return responseDAO.getAllResponses();
    }

    // Get Responses By Student
    public List<Response> getResponsesByStudent(int studentId) {

        if (studentId <= 0) {
            return null;
        }

        return responseDAO.getResponsesByStudent(studentId);
    }

    // Get Responses By Exam
    public List<Response> getResponsesByExam(int examId) {

        if (examId <= 0) {
            return null;
        }

        return responseDAO.getResponsesByExam(examId);
    }

    // Update Response
    public boolean updateResponse(Response response) {

        if (response == null || response.getResponseId() <= 0) {
            return false;
        }

        if (response.getSelectedAnswer() == null
                || response.getSelectedAnswer().trim().isEmpty()) {
            return false;
        }

        if (response.getMarksObtained() < 0) {
            return false;
        }

        if (response.getTimeTakenSeconds() < 0) {
            return false;
        }

        return responseDAO.updateResponse(response);
    }

    // Delete Response
    public boolean deleteResponse(int responseId) {

        if (responseId <= 0) {
            return false;
        }

        return responseDAO.deleteResponse(responseId);
    }
}