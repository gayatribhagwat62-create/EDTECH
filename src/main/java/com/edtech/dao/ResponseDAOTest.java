package com.edtech.dao;

import java.util.List;

import com.edtech.model.Response;

public class ResponseDAOTest {

    public static void main(String[] args) {

        ResponseDAO responseDAO = new ResponseDAO();

        // Test Create Response
        Response response = new Response();

        response.setStudentId(1);
        response.setQuestionId(1);
        response.setExamId(1);
        response.setSelectedAnswer("C");
        response.setCorrect(true);
        response.setMarksObtained(5);
        response.setTimeTakenSeconds(20);

        boolean created = responseDAO.createResponse(response);

        if (created) {
            System.out.println("Response created successfully!");
        } else {
            System.out.println("Response creation failed!");
        }

        // Test Get All Responses
        System.out.println();
        System.out.println("Testing getAllResponses()...");
        System.out.println("----------------------------------------");

        List<Response> responses = responseDAO.getAllResponses();

        if (responses != null && !responses.isEmpty()) {

            System.out.println("Total Responses: " + responses.size());

            for (Response r : responses) {

                System.out.println(
                        "Response ID: " + r.getResponseId()
                        + " | Student ID: " + r.getStudentId()
                        + " | Question ID: " + r.getQuestionId()
                        + " | Exam ID: " + r.getExamId()
                        + " | Answer: " + r.getSelectedAnswer()
                        + " | Correct: " + r.isCorrect()
                        + " | Marks: " + r.getMarksObtained()
                );
            }

        } else {

            System.out.println("No responses found!");
        }
    }
}