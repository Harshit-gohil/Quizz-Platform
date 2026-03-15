package com.Quizz.Quizz.Repository;

import com.Quizz.Quizz.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
