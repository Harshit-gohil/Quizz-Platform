package com.Quizz.Quizz.DTO;

public class StartQuizResponseDTO {

    private Long sessionId;
    private String message;

    public StartQuizResponseDTO(Long sessionId, String message) {
        this.sessionId = sessionId;
        this.message = message;
    }

    public StartQuizResponseDTO() {
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
