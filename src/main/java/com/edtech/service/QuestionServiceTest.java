package com.edtech.service;

import java.util.List;

import com.edtech.model.Question;

public class QuestionServiceTest {

    public static void main(String[] args) {

        QuestionService questionService = new QuestionService();

        // Test Get Question By ID
        Question question = questionService.getQuestionById(1);

        if (question != null) {

            System.out.println("Question fetched through Service successfully!");
            System.out.println("----------------------------------------");
            System.out.println("Question ID: " + question.getQuestionId());
            System.out.println("Question: " + question.getQuestionText());
            System.out.println("Type: " + question.getQuestionType());
            System.out.println("Option A: " + question.getOptionA());
            System.out.println("Option B: " + question.getOptionB());
            System.out.println("Option C: " + question.getOptionC());
            System.out.println("Option D: " + question.getOptionD());
            System.out.println("Correct Answer: " + question.getCorrectAnswer());
            System.out.println("Marks: " + question.getMarks());
            System.out.println("Difficulty: " + question.getDifficulty());
            System.out.println("Category: " + question.getCategory());
            System.out.println("Status: " + question.getStatus());

        } else {

            System.out.println("Question not found!");

        }

        // Test Get All Questions
        System.out.println();
        System.out.println("Testing getAllQuestions()...");
        System.out.println("----------------------------------------");

        List<Question> questions = questionService.getAllQuestions();

        if (questions != null && !questions.isEmpty()) {

            System.out.println("Total Questions: " + questions.size());

            for (Question q : questions) {

                System.out.println(
                        q.getQuestionId() + " - "
                        + q.getQuestionText()
                );
            }

        } else {

            System.out.println("No questions found!");
        }
    }
}