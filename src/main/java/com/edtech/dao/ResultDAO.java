package com.edtech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.edtech.model.Result;
import com.edtech.util.DBConnection;

public class ResultDAO {

    // Create Result
    public boolean createResult(Result result) {

        String sql = "INSERT INTO results "
                + "(student_id, exam_id, total_questions, attempted_questions, "
                + "correct_answers, wrong_answers, total_marks, marks_obtained, "
                + "percentage, result_status, time_taken_seconds) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, result.getStudentId());
            ps.setInt(2, result.getExamId());
            ps.setInt(3, result.getTotalQuestions());
            ps.setInt(4, result.getAttemptedQuestions());
            ps.setInt(5, result.getCorrectAnswers());
            ps.setInt(6, result.getWrongAnswers());
            ps.setDouble(7, result.getTotalMarks());
            ps.setDouble(8, result.getMarksObtained());
            ps.setDouble(9, result.getPercentage());
            ps.setString(10, result.getResultStatus());
            ps.setInt(11, result.getTimeTakenSeconds());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Result creation failed");
            e.printStackTrace();
            return false;
        }
    }

    // Get Result By ID
    public Result getResultById(int resultId) {

        String sql = "SELECT * FROM results WHERE result_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, resultId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractResult(rs);
            }

        } catch (Exception e) {
            System.out.println("Error fetching result");
            e.printStackTrace();
        }

        return null;
    }

    // Get All Results
    public List<Result> getAllResults() {

        List<Result> results = new ArrayList<>();

        String sql = "SELECT * FROM results ORDER BY result_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                results.add(extractResult(rs));
            }

        } catch (Exception e) {
            System.out.println("Error fetching results");
            e.printStackTrace();
        }

        return results;
    }

    // Get Results By Student
    public List<Result> getResultsByStudent(int studentId) {

        List<Result> results = new ArrayList<>();

        String sql = "SELECT * FROM results "
                + "WHERE student_id = ? ORDER BY result_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                results.add(extractResult(rs));
            }

        } catch (Exception e) {
            System.out.println("Error fetching student results");
            e.printStackTrace();
        }

        return results;
    }

    // Get Results By Exam
    public List<Result> getResultsByExam(int examId) {

        List<Result> results = new ArrayList<>();

        String sql = "SELECT * FROM results "
                + "WHERE exam_id = ? ORDER BY result_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                results.add(extractResult(rs));
            }

        } catch (Exception e) {
            System.out.println("Error fetching exam results");
            e.printStackTrace();
        }

        return results;
    }

    // Update Result
    public boolean updateResult(Result result) {

        String sql = "UPDATE results SET "
                + "total_questions = ?, "
                + "attempted_questions = ?, "
                + "correct_answers = ?, "
                + "wrong_answers = ?, "
                + "total_marks = ?, "
                + "marks_obtained = ?, "
                + "percentage = ?, "
                + "result_status = ?, "
                + "time_taken_seconds = ? "
                + "WHERE result_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, result.getTotalQuestions());
            ps.setInt(2, result.getAttemptedQuestions());
            ps.setInt(3, result.getCorrectAnswers());
            ps.setInt(4, result.getWrongAnswers());
            ps.setDouble(5, result.getTotalMarks());
            ps.setDouble(6, result.getMarksObtained());
            ps.setDouble(7, result.getPercentage());
            ps.setString(8, result.getResultStatus());
            ps.setInt(9, result.getTimeTakenSeconds());
            ps.setInt(10, result.getResultId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Result update failed");
            e.printStackTrace();
            return false;
        }
    }

    // Delete Result
    public boolean deleteResult(int resultId) {

        String sql = "DELETE FROM results WHERE result_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, resultId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Result deletion failed");
            e.printStackTrace();
            return false;
        }
    }

    // Convert ResultSet to Result object
    private Result extractResult(ResultSet rs) throws Exception {

        Result result = new Result();

        result.setResultId(rs.getInt("result_id"));
        result.setStudentId(rs.getInt("student_id"));
        result.setExamId(rs.getInt("exam_id"));
        result.setTotalQuestions(rs.getInt("total_questions"));
        result.setAttemptedQuestions(rs.getInt("attempted_questions"));
        result.setCorrectAnswers(rs.getInt("correct_answers"));
        result.setWrongAnswers(rs.getInt("wrong_answers"));
        result.setTotalMarks(rs.getDouble("total_marks"));
        result.setMarksObtained(rs.getDouble("marks_obtained"));
        result.setPercentage(rs.getDouble("percentage"));
        result.setResultStatus(rs.getString("result_status"));
        result.setTimeTakenSeconds(rs.getInt("time_taken_seconds"));
        result.setSubmittedAt(rs.getString("submitted_at"));

        return result;
    }
}