package com.Quizz.Quizz.Repository;

import com.Quizz.Quizz.model.QuizSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizSessionRepository extends JpaRepository<QuizSession, Long> {
}