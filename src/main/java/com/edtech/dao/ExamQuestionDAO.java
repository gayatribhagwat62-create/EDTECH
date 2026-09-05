package com.edtech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.edtech.model.Examquestion;
import com.edtech.util.DBConnection;

public class ExamQuestionDAO {

    // Create Exam Question
    public boolean createExamQuestion(Examquestion examQuestion) {

        String sql = "INSERT INTO exam_questions "
                + "(exam_id, question_id, marks, question_order, mandatory) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examQuestion.getExamId());
            ps.setInt(2, examQuestion.getQuestionId());
            ps.setDouble(3, examQuestion.getMarks());
            ps.setInt(4, examQuestion.getQuestionOrder());
            ps.setBoolean(5, examQuestion.isMandatory());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Exam Question creation failed");
            e.printStackTrace();
            return false;
        }
    }

    // Get Exam Question By ID
    public Examquestion getExamQuestionById(int examQuestionId) {

        String sql = "SELECT * FROM exam_questions "
                + "WHERE exam_question_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examQuestionId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractExamQuestion(rs);
            }

        } catch (Exception e) {
            System.out.println("Error fetching exam question");
            e.printStackTrace();
        }

        return null;
    }

    // Get All Exam Questions
    public List<Examquestion> getAllExamQuestions() {

        List<Examquestion> examQuestions = new ArrayList<>();

        String sql = "SELECT * FROM exam_questions "
                + "ORDER BY exam_question_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                examQuestions.add(extractExamQuestion(rs));
            }

        } catch (Exception e) {
            System.out.println("Error fetching exam questions");
            e.printStackTrace();
        }

        return examQuestions;
    }

    // Get Questions By Exam
    public List<Examquestion> getQuestionsByExam(int examId) {

        List<Examquestion> examQuestions = new ArrayList<>();

        String sql = "SELECT * FROM exam_questions "
                + "WHERE exam_id = ? "
                + "ORDER BY question_order";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                examQuestions.add(extractExamQuestion(rs));
            }

        } catch (Exception e) {
            System.out.println("Error fetching questions by exam");
            e.printStackTrace();
        }

        return examQuestions;
    }

    // Update Exam Question
    public boolean updateExamQuestion(Examquestion examQuestion) {

        String sql = "UPDATE exam_questions SET "
                + "marks = ?, "
                + "question_order = ?, "
                + "mandatory = ? "
                + "WHERE exam_question_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, examQuestion.getMarks());
            ps.setInt(2, examQuestion.getQuestionOrder());
            ps.setBoolean(3, examQuestion.isMandatory());
            ps.setInt(4, examQuestion.getExamQuestionId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Exam Question update failed");
            e.printStackTrace();
            return false;
        }
    }

    // Delete Exam Question
    public boolean deleteExamQuestion(int examQuestionId) {

        String sql = "DELETE FROM exam_questions "
                + "WHERE exam_question_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examQuestionId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Exam Question deletion failed");
            e.printStackTrace();
            return false;
        }
    }

    // Convert ResultSet to Examquestion object
    private Examquestion extractExamQuestion(ResultSet rs) throws Exception {

        Examquestion examQuestion = new Examquestion();

        examQuestion.setExamQuestionId(
                rs.getInt("exam_question_id"));

        examQuestion.setExamId(
                rs.getInt("exam_id"));

        examQuestion.setQuestionId(
                rs.getInt("question_id"));

        examQuestion.setMarks(
                rs.getDouble("marks"));

        examQuestion.setQuestionOrder(
                rs.getInt("question_order"));

        examQuestion.setMandatory(
                rs.getBoolean("mandatory"));

        examQuestion.setCreatedAt(
                rs.getString("created_at"));

        return examQuestion;
    }
}