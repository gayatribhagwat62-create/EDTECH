package com.edtech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.edtech.model.Response;
import com.edtech.util.DBConnection;

public class ResponseDAO {

    // Create Response
    public boolean createResponse(Response response) {

        String sql = "INSERT INTO responses "
                + "(student_id, question_id, exam_id, selected_answer, "
                + "correct, marks_obtained, time_taken_seconds) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, response.getStudentId());
            ps.setInt(2, response.getQuestionId());
            ps.setInt(3, response.getExamId());
            ps.setString(4, response.getSelectedAnswer());
            ps.setBoolean(5, response.isCorrect());
            ps.setDouble(6, response.getMarksObtained());
            ps.setInt(7, response.getTimeTakenSeconds());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Response creation failed");
            e.printStackTrace();
            return false;
        }
    }

    // Get Response By ID
    public Response getResponseById(int responseId) {

        String sql = "SELECT * FROM responses WHERE response_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, responseId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractResponse(rs);
            }

        } catch (Exception e) {
            System.out.println("Error fetching response");
            e.printStackTrace();
        }

        return null;
    }

    // Get All Responses
    public List<Response> getAllResponses() {

        List<Response> responses = new ArrayList<>();

        String sql = "SELECT * FROM responses ORDER BY response_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                responses.add(extractResponse(rs));
            }

        } catch (Exception e) {
            System.out.println("Error fetching responses");
            e.printStackTrace();
        }

        return responses;
    }

    // Get Responses By Student
    public List<Response> getResponsesByStudent(int studentId) {

        List<Response> responses = new ArrayList<>();

        String sql = "SELECT * FROM responses "
                + "WHERE student_id = ? ORDER BY response_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                responses.add(extractResponse(rs));
            }

        } catch (Exception e) {
            System.out.println("Error fetching student responses");
            e.printStackTrace();
        }

        return responses;
    }

    // Get Responses By Exam
    public List<Response> getResponsesByExam(int examId) {

        List<Response> responses = new ArrayList<>();

        String sql = "SELECT * FROM responses "
                + "WHERE exam_id = ? ORDER BY response_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                responses.add(extractResponse(rs));
            }

        } catch (Exception e) {
            System.out.println("Error fetching exam responses");
            e.printStackTrace();
        }

        return responses;
    }

    // Update Response
    public boolean updateResponse(Response response) {

        String sql = "UPDATE responses SET "
                + "selected_answer = ?, "
                + "correct = ?, "
                + "marks_obtained = ?, "
                + "time_taken_seconds = ? "
                + "WHERE response_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, response.getSelectedAnswer());
            ps.setBoolean(2, response.isCorrect());
            ps.setDouble(3, response.getMarksObtained());
            ps.setInt(4, response.getTimeTakenSeconds());
            ps.setInt(5, response.getResponseId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Response update failed");
            e.printStackTrace();
            return false;
        }
    }

    // Delete Response
    public boolean deleteResponse(int responseId) {

        String sql = "DELETE FROM responses WHERE response_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, responseId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Response deletion failed");
            e.printStackTrace();
            return false;
        }
    }

    // Convert ResultSet to Response object
    private Response extractResponse(ResultSet rs) throws Exception {

        Response response = new Response();

        response.setResponseId(rs.getInt("response_id"));
        response.setStudentId(rs.getInt("student_id"));
        response.setQuestionId(rs.getInt("question_id"));
        response.setExamId(rs.getInt("exam_id"));
        response.setSelectedAnswer(rs.getString("selected_answer"));
        response.setCorrect(rs.getBoolean("correct"));
        response.setMarksObtained(rs.getDouble("marks_obtained"));
        response.setTimeTakenSeconds(rs.getInt("time_taken_seconds"));
        response.setAnsweredAt(rs.getString("answered_at"));

        return response;
    }
}