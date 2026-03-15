package com.Quizz.Quizz.DTO;

public class ResultDTO {
    private Long sessionid;
    private int total;
    private int correctAnswers;
    private int WrongAnswers;
    private boolean passed;
    private boolean completed;

    public Long getSessionid() {
        return sessionid;
    }

    public void setSessionid(Long sessionid) {
        this.sessionid = sessionid;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public void setCorrectAnswers(int correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public int getWrongAnswers() {
        return WrongAnswers;
    }

    public void setWrongAnswers(int wrongAnswers) {
        WrongAnswers = wrongAnswers;
    }

    public boolean isPassed() {
        return passed;
    }

    public void setPassed(boolean passed) {
        this.passed = passed;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
