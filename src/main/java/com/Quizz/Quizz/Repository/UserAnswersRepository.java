package com.Quizz.Quizz.Repository;

import com.Quizz.Quizz.model.UserAnswers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserAnswersRepository extends JpaRepository<UserAnswers, Long> {

    int countByQuizSession_Id(Long sessionId);


    @Query("""
            SELECT ua.questions.id
            FROM UserAnswers ua
            WHERE ua.quizSession.id = :sessionId
        """)
        List<Long> findAnsweredQueId(@Param("sessionId") Long sessionId);

    List<UserAnswers> findByQuizSession_Id(Long sessionId);
}
