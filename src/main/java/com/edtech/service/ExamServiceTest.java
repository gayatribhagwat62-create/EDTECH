package com.edtech.service;

import java.util.List;

import com.edtech.model.Exam;

public class ExamServiceTest {

    public static void main(String[] args) {

        ExamService examService = new ExamService();

        // Test Get Exam By ID
        Exam exam = examService.getExamById(1);

        if (exam != null) {

            System.out.println("Exam fetched through Service successfully!");
            System.out.println("----------------------------------------");
            System.out.println("Exam ID: " + exam.getExamId());
            System.out.println("Title: " + exam.getTitle());
            System.out.println("Duration: "
                    + exam.getDurationMinutes() + " minutes");
            System.out.println("Total Questions: "
                    + exam.getTotalQuestions());
            System.out.println("Total Marks: "
                    + exam.getTotalMarks());
            System.out.println("Passing Marks: "
                    + exam.getPassingMarks());
            System.out.println("Difficulty: "
                    + exam.getDifficulty());
            System.out.println("Status: "
                    + exam.getStatus());

        } else {

            System.out.println("Exam not found!");

        }

        // Test Get All Exams
        System.out.println();
        System.out.println("Testing getAllExams()...");
        System.out.println("----------------------------------------");

        List<Exam> exams = examService.getAllExams();

        if (exams != null && !exams.isEmpty()) {

            System.out.println("Total Exams: " + exams.size());

            for (Exam e : exams) {
                System.out.println(
                        e.getExamId() + " - " + e.getTitle()
                );
            }

        } else {

            System.out.println("No exams found!");

        }
    }
}