package com.edtech.dao;

import java.util.List;

import com.edtech.model.Result;

public class ResultDAOTest {

    public static void main(String[] args) {

        ResultDAO resultDAO = new ResultDAO();

        // Test Create Result
        Result result = new Result();

        result.setStudentId(1);
        result.setExamId(1);
        result.setTotalQuestions(20);
        result.setAttemptedQuestions(18);
        result.setCorrectAnswers(16);
        result.setWrongAnswers(2);
        result.setTotalMarks(100);
        result.setMarksObtained(80);
        result.setPercentage(80);
        result.setResultStatus("PASS");
        result.setTimeTakenSeconds(2400);

//        boolean created = resultDAO.createResult(result);
//
//        if (created) {
//            System.out.println("Result created successfully!");
//        } else {
//            System.out.println("Result creation failed!");
//        }

        // Test Get All Results
        System.out.println();
        System.out.println("Testing getAllResults()...");
        System.out.println("----------------------------------------");

        List<Result> results = resultDAO.getAllResults();

        if (results != null && !results.isEmpty()) {

            System.out.println("Total Results: " + results.size());

            for (Result r : results) {

                System.out.println(
                        "Result ID: " + r.getResultId()
                        + " | Student ID: " + r.getStudentId()
                        + " | Exam ID: " + r.getExamId()
                        + " | Marks: " + r.getMarksObtained()
                        + " | Percentage: " + r.getPercentage()
                        + " | Status: " + r.getResultStatus()
                );
            }

        } else {

            System.out.println("No results found!");
        }
    }
}