package com.edtech.service;

import java.util.List;

import com.edtech.model.Examquestion;

public class ExamQuestionServiceTest {

    public static void main(String[] args) {

        ExamQuestionService service = new ExamQuestionService();

        // Test Get Exam Question By ID
        Examquestion examQuestion = service.getExamQuestionById(1);

        if (examQuestion != null) {

            System.out.println("Exam Question fetched through Service successfully!");
            System.out.println("----------------------------------------");
            System.out.println("Exam Question ID: " + examQuestion.getExamQuestionId());
            System.out.println("Exam ID: " + examQuestion.getExamId());
            System.out.println("Question ID: " + examQuestion.getQuestionId());
            System.out.println("Marks: " + examQuestion.getMarks());
            System.out.println("Question Order: " + examQuestion.getQuestionOrder());
            System.out.println("Mandatory: " + examQuestion.isMandatory());

        } else {

            System.out.println("Exam Question not found!");
        }

        // Test Get All Exam Questions
        System.out.println();
        System.out.println("Testing getAllExamQuestions()...");
        System.out.println("----------------------------------------");

        List<Examquestion> examQuestions =
                service.getAllExamQuestions();

        if (examQuestions != null && !examQuestions.isEmpty()) {

            System.out.println(
                    "Total Exam Questions: " + examQuestions.size());

            for (Examquestion eq : examQuestions) {

                System.out.println(
                        eq.getExamQuestionId()
                        + " - Exam: " + eq.getExamId()
                        + " - Question: " + eq.getQuestionId()
                        + " - Marks: " + eq.getMarks()
                );
            }

        } else {

            System.out.println("No exam questions found!");
        }
    }
}