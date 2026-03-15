package com.Quizz.Quizz.DTO;


public class QuizStatusResponseDTO {
    private boolean completed;
    private String message;

    public QuizStatusResponseDTO(boolean completed, String message) {
        this.completed = completed;
        this.message = message;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getMessage() {
        return message;
    }
}


