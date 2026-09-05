package com.edtech.dao;

import java.util.List;

import com.edtech.model.Examquestion;

public class ExamQuestionDAOTest {

    public static void main(String[] args) {

        ExamQuestionDAO examQuestionDAO = new ExamQuestionDAO();

        // Test Create Exam Question
        Examquestion examQuestion = new Examquestion();

        examQuestion.setExamId(1);
        examQuestion.setQuestionId(1);
        examQuestion.setMarks(5);
        examQuestion.setQuestionOrder(1);
        examQuestion.setMandatory(true);

        boolean created = examQuestionDAO.createExamQuestion(examQuestion);

        if (created) {
            System.out.println("Exam Question created successfully!");
        } else {
            System.out.println("Exam Question creation failed!");
        }

        // Test Get All Exam Questions
        System.out.println();
        System.out.println("Testing getAllExamQuestions()...");
        System.out.println("----------------------------------------");

        List<Examquestion> examQuestions =
                examQuestionDAO.getAllExamQuestions();

        if (examQuestions != null && !examQuestions.isEmpty()) {

            System.out.println(
                    "Total Exam Questions: " + examQuestions.size());

            for (Examquestion eq : examQuestions) {

                System.out.println(
                        "Exam Question ID: " + eq.getExamQuestionId()
                        + " | Exam ID: " + eq.getExamId()
                        + " | Question ID: " + eq.getQuestionId()
                        + " | Marks: " + eq.getMarks()
                        + " | Order: " + eq.getQuestionOrder()
                        + " | Mandatory: " + eq.isMandatory()
                );
            }

        } else {

            System.out.println("No exam questions found!");
        }
    }
}