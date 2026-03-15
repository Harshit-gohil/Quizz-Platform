package com.Quizz.Quizz.DTO;

public class SubmitAnswerRequestDTO {
    private Long sessionId;        // QuizSession ID
    private Long questionId;       // Question ID
    private String selectedOption; // A / B / C / D

    public SubmitAnswerRequestDTO() {
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getSelectedOption() {
        return selectedOption;
    }

    public void setSelectedOption(String selectedOption) {
        this.selectedOption = selectedOption;
    }
}
