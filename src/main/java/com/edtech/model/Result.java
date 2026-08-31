package com.edtech.model;

public class Result {
	private int resultId;
	private int examId;
	private int studentId;
	private int totalQuestions;
	private int attemptedQuestions;
	private int correctAnswers;
	private int wrongAnswers;
	private double totalMarks;
	private double marksObtained;
	private double percentage;
	private String resultStatus;
	private int timeTakenSeconds;
	private String submittedAt;
	public int getResultId() {
		return resultId;
	}
	public void setResultId(int resultId) {
		this.resultId = resultId;
	}
	public int getExamId() {
		return examId;
	}
	public void setExamId(int examId) {
		this.examId = examId;
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public int getTotalQuestions() {
		return totalQuestions;
	}
	public void setTotalQuestions(int totalQuestions) {
		this.totalQuestions = totalQuestions;
	}
	public int getAttemptedQuestions() {
		return attemptedQuestions;
	}
	public void setAttemptedQuestions(int attemptedQuestions) {
		this.attemptedQuestions = attemptedQuestions;
	}
	public int getCorrectAnswers() {
		return correctAnswers;
	}
	public void setCorrectAnswers(int correctAnswers) {
		this.correctAnswers = correctAnswers;
	}
	public int getWrongAnswers() {
		return wrongAnswers;
	}
	public void setWrongAnswers(int wrongAnswers) {
		this.wrongAnswers = wrongAnswers;
	}
	public double getTotalMarks() {
		return totalMarks;
	}
	public void setTotalMarks(double totalMarks) {
		this.totalMarks = totalMarks;
	}
	public double getMarksObtained() {
		return marksObtained;
	}
	public void setMarksObtained(double marksObtained) {
		this.marksObtained = marksObtained;
	}
	public double getPercentage() {
		return percentage;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	public String getResultStatus() {
		return resultStatus;
	}
	public void setResultStatus(String resultStatus) {
		this.resultStatus = resultStatus;
	}
	public int getTimeTakenSeconds() {
		return timeTakenSeconds;
	}
	public void setTimeTakenSeconds(int timeTakenSeconds) {
		this.timeTakenSeconds = timeTakenSeconds;
	}
	public String getSubmittedAt() {
		return submittedAt;
	}
	public void setSubmittedAt(String submittedAt) {
		this.submittedAt = submittedAt;
	}
}
