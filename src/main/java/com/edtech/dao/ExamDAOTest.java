package com.edtech.dao;

import com.edtech.model.Exam;

public class ExamDAOTest {

    public static void main(String[] args) {

        ExamDAO examDAO = new ExamDAO();

        int examId = 1;

        boolean result =
                examDAO.updateExamStatus(examId, "ACTIVE");

        if (result) {

            System.out.println("Exam status updated successfully!");

            Exam exam = examDAO.getExamById(examId);

            if (exam != null) {
                System.out.println("----------------------------");
                System.out.println("Exam ID: " + exam.getExamId());
                System.out.println("Title: " + exam.getTitle());
                System.out.println("New Status: " + exam.getStatus());
            }

        } else {

            System.out.println("Exam status update failed!");

        }
    }
}