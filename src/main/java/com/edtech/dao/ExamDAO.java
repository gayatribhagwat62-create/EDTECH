package com.edtech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.edtech.model.Exam;
import com.edtech.util.DBConnection;

public class ExamDAO {

    // 1. Create Exam
    public boolean createExam(Exam exam) {

        String sql = "INSERT INTO exams "
                + "(title, description, duration_minutes, total_questions, "
                + "total_marks, passing_marks, exam_type, difficulty, "
                + "status, start_time, end_time, created_by) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, exam.getTitle());
            ps.setString(2, exam.getDescription());
            ps.setInt(3, exam.getDurationMinutes());
            ps.setInt(4, exam.getTotalQuestions());
            ps.setDouble(5, exam.getTotalMarks());
            ps.setDouble(6, exam.getPassingMarks());
            ps.setString(7, exam.getExamType());
            ps.setString(8, exam.getDifficulty());
            ps.setString(9, exam.getStatus());

            if (exam.getStartTime() != null && !exam.getStartTime().isEmpty()) {
                ps.setTimestamp(
                    10,
                    java.sql.Timestamp.valueOf(exam.getStartTime())
                );
            } else {
                ps.setTimestamp(10, null);
            }

            if (exam.getEndTime() != null && !exam.getEndTime().isEmpty()) {
                ps.setTimestamp(
                    11,
                    java.sql.Timestamp.valueOf(exam.getEndTime())
                );
            } else {
                ps.setTimestamp(11, null);
            }

            ps.setInt(12, exam.getCreatedBy());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // 2. Get Exam By ID
    public Exam getExamById(int examId) {

        String sql = "SELECT * FROM exams WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Exam exam = new Exam();

                exam.setExamId(rs.getInt("exam_id"));
                exam.setTitle(rs.getString("title"));
                exam.setDescription(rs.getString("description"));
                exam.setDurationMinutes(rs.getInt("duration_minutes"));
                exam.setTotalQuestions(rs.getInt("total_questions"));
                exam.setTotalMarks(rs.getDouble("total_marks"));
                exam.setPassingMarks(rs.getDouble("passing_marks"));
                exam.setExamType(rs.getString("exam_type"));
                exam.setDifficulty(rs.getString("difficulty"));
                exam.setStatus(rs.getString("status"));

                if (rs.getTimestamp("start_time") != null) {
                    exam.setStartTime(
                        rs.getTimestamp("start_time").toString()
                    );
                }

                if (rs.getTimestamp("end_time") != null) {
                    exam.setEndTime(
                        rs.getTimestamp("end_time").toString()
                    );
                }

                exam.setCreatedBy(rs.getInt("created_by"));

                if (rs.getTimestamp("created_at") != null) {
                    exam.setCreatedAt(
                        rs.getTimestamp("created_at").toString()
                    );
                }

                if (rs.getTimestamp("updated_at") != null) {
                    exam.setUpdatedAt(
                        rs.getTimestamp("updated_at").toString()
                    );
                }

                return exam;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    // 3. Get All Exams
    public List<Exam> getAllExams() {

        List<Exam> exams = new ArrayList<>();

        String sql = "SELECT * FROM exams ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Exam exam = new Exam();

                exam.setExamId(rs.getInt("exam_id"));
                exam.setTitle(rs.getString("title"));
                exam.setDescription(rs.getString("description"));
                exam.setDurationMinutes(rs.getInt("duration_minutes"));
                exam.setTotalQuestions(rs.getInt("total_questions"));
                exam.setTotalMarks(rs.getDouble("total_marks"));
                exam.setPassingMarks(rs.getDouble("passing_marks"));
                exam.setExamType(rs.getString("exam_type"));
                exam.setDifficulty(rs.getString("difficulty"));
                exam.setStatus(rs.getString("status"));

                if (rs.getTimestamp("start_time") != null) {
                    exam.setStartTime(
                        rs.getTimestamp("start_time").toString()
                    );
                }

                if (rs.getTimestamp("end_time") != null) {
                    exam.setEndTime(
                        rs.getTimestamp("end_time").toString()
                    );
                }

                exam.setCreatedBy(rs.getInt("created_by"));

                if (rs.getTimestamp("created_at") != null) {
                    exam.setCreatedAt(
                        rs.getTimestamp("created_at").toString()
                    );
                }

                if (rs.getTimestamp("updated_at") != null) {
                    exam.setUpdatedAt(
                        rs.getTimestamp("updated_at").toString()
                    );
                }

                exams.add(exam);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exams;
    }


    // 4. Get Exams By Creator
    public List<Exam> getExamsByCreator(int createdBy) {

        List<Exam> exams = new ArrayList<>();

        String sql = "SELECT * FROM exams "
                + "WHERE created_by = ? "
                + "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, createdBy);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Exam exam = new Exam();

                exam.setExamId(rs.getInt("exam_id"));
                exam.setTitle(rs.getString("title"));
                exam.setDescription(rs.getString("description"));
                exam.setDurationMinutes(rs.getInt("duration_minutes"));
                exam.setTotalQuestions(rs.getInt("total_questions"));
                exam.setTotalMarks(rs.getDouble("total_marks"));
                exam.setPassingMarks(rs.getDouble("passing_marks"));
                exam.setExamType(rs.getString("exam_type"));
                exam.setDifficulty(rs.getString("difficulty"));
                exam.setStatus(rs.getString("status"));

                if (rs.getTimestamp("start_time") != null) {
                    exam.setStartTime(
                        rs.getTimestamp("start_time").toString()
                    );
                }

                if (rs.getTimestamp("end_time") != null) {
                    exam.setEndTime(
                        rs.getTimestamp("end_time").toString()
                    );
                }

                exam.setCreatedBy(rs.getInt("created_by"));

                if (rs.getTimestamp("created_at") != null) {
                    exam.setCreatedAt(
                        rs.getTimestamp("created_at").toString()
                    );
                }

                if (rs.getTimestamp("updated_at") != null) {
                    exam.setUpdatedAt(
                        rs.getTimestamp("updated_at").toString()
                    );
                }

                exams.add(exam);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exams;
    }


    // 5. Update Exam
    public boolean updateExam(Exam exam) {

        String sql = "UPDATE exams SET "
                + "title = ?, "
                + "description = ?, "
                + "duration_minutes = ?, "
                + "total_questions = ?, "
                + "total_marks = ?, "
                + "passing_marks = ?, "
                + "exam_type = ?, "
                + "difficulty = ?, "
                + "status = ?, "
                + "start_time = ?, "
                + "end_time = ?, "
                + "updated_at = CURRENT_TIMESTAMP "
                + "WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, exam.getTitle());
            ps.setString(2, exam.getDescription());
            ps.setInt(3, exam.getDurationMinutes());
            ps.setInt(4, exam.getTotalQuestions());
            ps.setDouble(5, exam.getTotalMarks());
            ps.setDouble(6, exam.getPassingMarks());
            ps.setString(7, exam.getExamType());
            ps.setString(8, exam.getDifficulty());
            ps.setString(9, exam.getStatus());

            if (exam.getStartTime() != null && !exam.getStartTime().isEmpty()) {
                ps.setTimestamp(
                    10,
                    java.sql.Timestamp.valueOf(exam.getStartTime())
                );
            } else {
                ps.setTimestamp(10, null);
            }

            if (exam.getEndTime() != null && !exam.getEndTime().isEmpty()) {
                ps.setTimestamp(
                    11,
                    java.sql.Timestamp.valueOf(exam.getEndTime())
                );
            } else {
                ps.setTimestamp(11, null);
            }

            ps.setInt(12, exam.getExamId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // 6. Delete Exam
    public boolean deleteExam(int examId) {

        String sql = "DELETE FROM exams WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // 7. Update Exam Status
    public boolean updateExamStatus(int examId, String status) {

        String sql = "UPDATE exams SET "
                + "status = ?, "
                + "updated_at = CURRENT_TIMESTAMP "
                + "WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, examId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}