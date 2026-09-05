package com.edtech.service;

import java.util.List;

import com.edtech.dao.ResultDAO;
import com.edtech.model.Result;

public class ResultService {

    private ResultDAO resultDAO;

    public ResultService() {
        resultDAO = new ResultDAO();
    }

    // Create Result
    public boolean createResult(Result result) {
        return resultDAO.createResult(result);
    }

    // Get Result By ID
    public Result getResultById(int resultId) {
        return resultDAO.getResultById(resultId);
    }

    // Get All Results
    public List<Result> getAllResults() {
        return resultDAO.getAllResults();
    }

    // Get Results By Student
    public List<Result> getResultsByStudent(int studentId) {
        return resultDAO.getResultsByStudent(studentId);
    }

    // Get Results By Exam
    public List<Result> getResultsByExam(int examId) {
        return resultDAO.getResultsByExam(examId);
    }

    // Update Result
    public boolean updateResult(Result result) {
        return resultDAO.updateResult(result);
    }

    // Delete Result
    public boolean deleteResult(int resultId) {
        return resultDAO.deleteResult(resultId);
    }
}