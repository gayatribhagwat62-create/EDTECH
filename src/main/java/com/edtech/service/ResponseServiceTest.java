package com.edtech.service;

import java.util.List;

import com.edtech.model.Response;

public class ResponseServiceTest {

    public static void main(String[] args) {

        ResponseService responseService = new ResponseService();

        // Test Get Response By ID
        Response response = responseService.getResponseById(1);

        if (response != null) {

            System.out.println("Response fetched through Service successfully!");
            System.out.println("----------------------------------------");
            System.out.println("Response ID: " + response.getResponseId());
            System.out.println("Student ID: " + response.getStudentId());
            System.out.println("Question ID: " + response.getQuestionId());
            System.out.println("Exam ID: " + response.getExamId());
            System.out.println("Selected Answer: " + response.getSelectedAnswer());
            System.out.println("Correct: " + response.isCorrect());
            System.out.println("Marks Obtained: " + response.getMarksObtained());
            System.out.println("Time Taken: "
                    + response.getTimeTakenSeconds() + " seconds");

        } else {

            System.out.println("Response not found!");

        }

        // Test Get All Responses
        System.out.println();
        System.out.println("Testing getAllResponses()...");
        System.out.println("----------------------------------------");

        List<Response> responses = responseService.getAllResponses();

        if (responses != null && !responses.isEmpty()) {

            System.out.println("Total Responses: " + responses.size());

            for (Response r : responses) {

                System.out.println(
                        r.getResponseId()
                        + " - Student: " + r.getStudentId()
                        + " - Question: " + r.getQuestionId()
                        + " - Answer: " + r.getSelectedAnswer()
                );
            }

        } else {

            System.out.println("No responses found!");
        }
    }
}