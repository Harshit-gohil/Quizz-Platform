package com.Quizz.Quizz.service;

import com.Quizz.Quizz.Repository.QuestionsRepository;
import com.Quizz.Quizz.Repository.QuizSessionRepository;
import com.Quizz.Quizz.Repository.UserAnswersRepository;
import com.Quizz.Quizz.Repository.UserRepository;
import com.Quizz.Quizz.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private QuestionsRepository questionsRepository;
    private UserRepository userRepository;
    private QuizSessionRepository quizSessionRepository;
    private UserAnswersRepository userAnswersRepository;

    public UserService(QuestionsRepository questionsRepository,
                       UserRepository userRepository,
                       QuizSessionRepository quizSessionRepository,
                       UserAnswersRepository userAnswersRepository) {
        this.questionsRepository = questionsRepository;
        this.userRepository = userRepository;
        this.quizSessionRepository = quizSessionRepository;
        this.userAnswersRepository = userAnswersRepository;
    }

    public Long createUser(String username) {

        if (username == null || username.trim().isEmpty()) {
            throw new RuntimeException("Username cannot be empty");
        }

        User user = new User();
        user.setUsername(username);

        userRepository.save(user);
        return user.getUserId();
    }


}
