package com.Quizz.Quizz.service;

import com.Quizz.Quizz.DTO.QuestionResponseDTO;
import com.Quizz.Quizz.DTO.ResultDTO;
import com.Quizz.Quizz.DTO.SubmitAnswerRequestDTO;
import com.Quizz.Quizz.Repository.QuestionsRepository;
import com.Quizz.Quizz.Repository.QuizSessionRepository;
import com.Quizz.Quizz.Repository.UserAnswersRepository;
import com.Quizz.Quizz.Repository.UserRepository;
import com.Quizz.Quizz.model.Questions;
import com.Quizz.Quizz.model.QuizSession;
import com.Quizz.Quizz.model.User;
import com.Quizz.Quizz.model.UserAnswers;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class QuizService {
    private QuestionsRepository questionsRepository;
    private UserRepository userRepository;
    private QuizSessionRepository quizSessionRepository;
    private UserAnswersRepository userAnswersRepository;

    public QuizService(QuestionsRepository questionsRepository,
                       UserRepository userRepository,
                       QuizSessionRepository quizSessionRepository,
                       UserAnswersRepository userAnswersRepository) {
        this.questionsRepository = questionsRepository;
        this.userRepository = userRepository;
        this.quizSessionRepository = quizSessionRepository;
        this.userAnswersRepository = userAnswersRepository;
    }

    public Long StartQuiz(Long userId){
        User user=userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User Not Found"));

        QuizSession Session=new QuizSession();
        Session.setUser(user);
        Session.setCreatedAt(LocalDateTime.now());
        Session.setCompleted(false);

        quizSessionRepository.save(Session);
        return Session.getId();
    }


    public QuestionResponseDTO getNewQuestion(Long sessionId) {

        QuizSession session = quizSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if (Boolean.TRUE.equals(session.getCompleted())) return null;

        Integer served = session.getQuestionsServed() == null ? 0 : session.getQuestionsServed();

        if (served >= 5) {
            session.setCompleted(true);
            quizSessionRepository.save(session);
            return null;
        }

        List<Long> answeredIds = userAnswersRepository.findAnsweredQueId(sessionId);

        long total = (answeredIds == null || answeredIds.isEmpty())
                ? questionsRepository.countAll()
                : questionsRepository.countExcluding(answeredIds);
        if (total == 0) {
            session.setCompleted(true);
            quizSessionRepository.save(session);
            return null;
        }
        int offset = new Random().nextInt((int) total);

        Questions question = (answeredIds == null || answeredIds.isEmpty())
                ? questionsRepository.findRandom(offset)
                : questionsRepository.findRandomExcluding(answeredIds, offset);

        session.setQuestionsServed(served + 1);
        quizSessionRepository.save(session);

        return mapToDTO(question);
    }

    QuestionResponseDTO mapToDTO(Questions q) {
        QuestionResponseDTO dto = new QuestionResponseDTO();
        dto.setQuestionId(q.getId());
        dto.setQuestion(q.getQuestion());
        dto.setA(q.getA());
        dto.setB(q.getB());
        dto.setC(q.getC());
        dto.setD(q.getD());
        return dto;
    }



    public String submitAnswer(SubmitAnswerRequestDTO dto) {

        QuizSession quizSession = quizSessionRepository.findById(dto.getSessionId())
                .orElseThrow(() -> new RuntimeException("Quiz session not found"));

        if (Boolean.TRUE.equals(quizSession.getCompleted())) {
            throw new RuntimeException("Quiz already completed.");
        }

        int answeredCount = userAnswersRepository.countByQuizSession_Id(dto.getSessionId());

        if (answeredCount >= 5) {
            quizSession.setCompleted(true);
            quizSessionRepository.save(quizSession);
            throw new RuntimeException("Quiz already completed.");
        }

        Questions question = questionsRepository.findById(dto.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found"));

        boolean isCorrect =
                question.getAnswer() == dto.getSelectedOption().charAt(0);

        UserAnswers userAnswer = new UserAnswers();
        userAnswer.setQuizSession(quizSession);
        userAnswer.setQuestions(question);
        userAnswer.setSelectedOption(dto.getSelectedOption());
        userAnswer.setCorrect(isCorrect);
        userAnswer.setAnsweredAt(LocalDateTime.now());

        userAnswersRepository.save(userAnswer);

        // 🔥 Mark completed AFTER saving the 5th answer
        if (answeredCount + 1 >= 5) {
            quizSession.setCompleted(true);
            quizSessionRepository.save(quizSession);
        }

        return isCorrect ? "Correct answer" : "Wrong answer";
    }

    public ResultDTO result(Long sessionid){
        QuizSession quizSession=quizSessionRepository.findById(sessionid).orElseThrow(() -> new RuntimeException("Quiz session not found"));

        if (!Boolean.TRUE.equals(quizSession.getCompleted())) {
            throw new RuntimeException("Quiz not completed yet.");
        }

        List<UserAnswers> userAnswers=userAnswersRepository.findByQuizSession_Id(sessionid);

        int totalque =userAnswers.size();

        int correctAns=0;

        for (UserAnswers Ua:userAnswers){
            if (Ua.isCorrect()){
                correctAns++;
            }
        }

        int wrongAns=totalque-correctAns;

        double perc=(correctAns*100.0)/5;

        boolean passed=perc>=60;

        ResultDTO resultDTO=new ResultDTO();
        resultDTO.setSessionid(sessionid);
        resultDTO.setTotal(totalque);
        resultDTO.setCorrectAnswers(correctAns);
        resultDTO.setWrongAnswers(wrongAns);
        resultDTO.setCompleted(true);
        resultDTO.setPassed(passed);

        return resultDTO;
    }


}
