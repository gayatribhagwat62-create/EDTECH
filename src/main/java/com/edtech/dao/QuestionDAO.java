package com.edtech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.edtech.model.Question;
import com.edtech.util.DBConnection;

public class QuestionDAO {

    // Create Question
    public boolean createQuestion(Question question) {

        String sql = "INSERT INTO questions "
                + "(question_text, question_type, option_a, option_b, "
                + "option_c, option_d, correct_answer, marks, difficulty, "
                + "category, explanation, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, question.getQuestionText());
            ps.setString(2, question.getQuestionType());
            ps.setString(3, question.getOptionA());
            ps.setString(4, question.getOptionB());
            ps.setString(5, question.getOptionC());
            ps.setString(6, question.getOptionD());
            ps.setString(7, question.getCorrectAnswer());
            ps.setDouble(8, question.getMarks());
            ps.setString(9, question.getDifficulty());
            ps.setString(10, question.getCategory());
            ps.setString(11, question.getExplanation());
            ps.setString(12, question.getStatus());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Question creation failed");
            e.printStackTrace();
            return false;
        }
    }

    // Get Question By ID
    public Question getQuestionById(int questionId) {

        String sql = "SELECT * FROM questions WHERE question_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, questionId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractQuestion(rs);
            }

        } catch (Exception e) {
            System.out.println("Error fetching question");
            e.printStackTrace();
        }

        return null;
    }

    // Get All Questions
    public List<Question> getAllQuestions() {

        List<Question> questions = new ArrayList<>();

        String sql = "SELECT * FROM questions ORDER BY question_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                questions.add(extractQuestion(rs));
            }

        } catch (Exception e) {
            System.out.println("Error fetching questions");
            e.printStackTrace();
        }

        return questions;
    }

    // Update Question
    public boolean updateQuestion(Question question) {

        String sql = "UPDATE questions SET "
                + "question_text = ?, "
                + "question_type = ?, "
                + "option_a = ?, "
                + "option_b = ?, "
                + "option_c = ?, "
                + "option_d = ?, "
                + "correct_answer = ?, "
                + "marks = ?, "
                + "difficulty = ?, "
                + "category = ?, "
                + "explanation = ?, "
                + "status = ?, "
                + "updated_at = CURRENT_TIMESTAMP "
                + "WHERE question_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, question.getQuestionText());
            ps.setString(2, question.getQuestionType());
            ps.setString(3, question.getOptionA());
            ps.setString(4, question.getOptionB());
            ps.setString(5, question.getOptionC());
            ps.setString(6, question.getOptionD());
            ps.setString(7, question.getCorrectAnswer());
            ps.setDouble(8, question.getMarks());
            ps.setString(9, question.getDifficulty());
            ps.setString(10, question.getCategory());
            ps.setString(11, question.getExplanation());
            ps.setString(12, question.getStatus());
            ps.setInt(13, question.getQuestionId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Question update failed");
            e.printStackTrace();
            return false;
        }
    }

    // Update Question Status
    public boolean updateQuestionStatus(int questionId, String status) {

        String sql = "UPDATE questions SET "
                + "status = ?, "
                + "updated_at = CURRENT_TIMESTAMP "
                + "WHERE question_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, questionId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Question status update failed");
            e.printStackTrace();
            return false;
        }
    }

    // Delete Question
    public boolean deleteQuestion(int questionId) {

        String sql = "DELETE FROM questions WHERE question_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, questionId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Question deletion failed");
            e.printStackTrace();
            return false;
        }
    }

    // Convert ResultSet to Question object
    private Question extractQuestion(ResultSet rs) throws Exception {

        Question question = new Question();

        question.setQuestionId(rs.getInt("question_id"));
        question.setQuestionText(rs.getString("question_text"));
        question.setQuestionType(rs.getString("question_type"));
        question.setOptionA(rs.getString("option_a"));
        question.setOptionB(rs.getString("option_b"));
        question.setOptionC(rs.getString("option_c"));
        question.setOptionD(rs.getString("option_d"));
        question.setCorrectAnswer(rs.getString("correct_answer"));
        question.setMarks(rs.getDouble("marks"));
        question.setDifficulty(rs.getString("difficulty"));
        question.setCategory(rs.getString("category"));
        question.setExplanation(rs.getString("explanation"));
        question.setStatus(rs.getString("status"));
        question.setCreatedAt(rs.getString("created_at"));
        question.setUpdatedAt(rs.getString("updated_at"));

        return question;
    }
}