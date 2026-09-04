package com.edtech.dao;

import java.util.List;

import com.edtech.model.Question;

public class QuestionDAOTest {

    public static void main(String[] args) {

        QuestionDAO questionDAO = new QuestionDAO();

        // Test Create Question
        Question question = new Question();

        question.setQuestionText("Which keyword is used to inherit a class in Java?");
        question.setQuestionType("MCQ");
        question.setOptionA("this");
        question.setOptionB("super");
        question.setOptionC("extends");
        question.setOptionD("implements");
        question.setCorrectAnswer("C");
        question.setMarks(5);
        question.setDifficulty("EASY");
        question.setCategory("Java");
        question.setExplanation("The extends keyword is used for class inheritance.");
        question.setStatus("ACTIVE");

        boolean created = questionDAO.createQuestion(question);

        if (created) {
            System.out.println("Question created successfully!");
        } else {
            System.out.println("Question creation failed!");
        }

        // Test Get All Questions
        System.out.println();
        System.out.println("Testing getAllQuestions()...");
        System.out.println("----------------------------------------");

        List<Question> questions = questionDAO.getAllQuestions();

        if (questions != null && !questions.isEmpty()) {

            System.out.println("Total Questions: " + questions.size());

            for (Question q : questions) {

                System.out.println(
                        "Question ID: " + q.getQuestionId()
                        + " | " + q.getQuestionText()
                );
            }

        } else {

            System.out.println("No questions found!");
        }
    }
}