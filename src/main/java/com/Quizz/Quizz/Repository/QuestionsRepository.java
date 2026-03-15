package com.Quizz.Quizz.Repository;

import com.Quizz.Quizz.model.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface QuestionsRepository extends JpaRepository<Questions, Long> {

  @Query(value = "SELECT COUNT(*) FROM questions", nativeQuery = true)
  long countAll();

  @Query(value = """
            SELECT COUNT(*) 
            FROM questions 
            WHERE id NOT IN (:answeredIds)
            """, nativeQuery = true)
  long countExcluding(@Param("answeredIds") List<Long> answeredIds);

  @Query(value = """
            SELECT * 
            FROM questions 
            LIMIT 1 OFFSET :offset
            """, nativeQuery = true)
  Questions findRandom(@Param("offset") int offset);

  @Query(value = """
            SELECT * 
            FROM questions
            WHERE id NOT IN (:answeredIds)
            LIMIT 1 OFFSET :offset
            """, nativeQuery = true)
  Questions findRandomExcluding(
          @Param("answeredIds") List<Long> answeredIds,
          @Param("offset") int offset
  );
}


