package com.edtech.service;

import java.util.List;

import com.edtech.model.Result;

public class ResultServiceTest {

    public static void main(String[] args) {

        ResultService resultService = new ResultService();

        // Test Get Result By ID
        int resultId = 1;

        Result result = resultService.getResultById(resultId);

        if (result != null) {

            System.out.println("Result fetched through Service successfully!");
            System.out.println("----------------------------------------");
            System.out.println("Result ID: " + result.getResultId());
            System.out.println("Student ID: " + result.getStudentId());
            System.out.println("Exam ID: " + result.getExamId());
            System.out.println("Total Questions: " + result.getTotalQuestions());
            System.out.println("Attempted Questions: " + result.getAttemptedQuestions());
            System.out.println("Correct Answers: " + result.getCorrectAnswers());
            System.out.println("Wrong Answers: " + result.getWrongAnswers());
            System.out.println("Total Marks: " + result.getTotalMarks());
            System.out.println("Marks Obtained: " + result.getMarksObtained());
            System.out.println("Percentage: " + result.getPercentage());
            System.out.println("Result Status: " + result.getResultStatus());
            System.out.println("Time Taken: " + result.getTimeTakenSeconds() + " seconds");

        } else {

            System.out.println("Result not found!");
        }

        // Test getAllResults()
        System.out.println();
        System.out.println("Testing getAllResults()...");
        System.out.println("----------------------------------------");

        List<Result> results = resultService.getAllResults();

        if (results != null && !results.isEmpty()) {

            System.out.println("Total Results: " + results.size());

            for (Result r : results) {

                System.out.println(
                        r.getResultId()
                        + " - Student: " + r.getStudentId()
                        + " - Exam: " + r.getExamId()
                        + " - Marks: " + r.getMarksObtained()
                        + " - Status: " + r.getResultStatus()
                );
            }

        } else {

            System.out.println("No results found!");
        }
    }
}