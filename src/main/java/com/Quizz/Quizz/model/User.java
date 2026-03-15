package com.Quizz.Quizz.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long User_id;

    @Column(unique = true,nullable = false)
    private String Username;

    @CreationTimestamp
    private LocalDateTime CreatedAt;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    private List<QuizSession> quizSessions=new ArrayList<>();

    public Long getUserId() {
        return User_id;
    }

    public void setUserId(Long user_id) {
        User_id = user_id;
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public LocalDateTime getCreatedAt() {
        return CreatedAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        CreatedAt = createdAt;
    }

    public List<QuizSession> getQuizSessions() {
        return quizSessions;
    }

    public void setQuizSessions(List<QuizSession> quizSessions) {
        this.quizSessions = quizSessions;
    }


}
