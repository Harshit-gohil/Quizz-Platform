package com.Quizz.Quizz.Controller;

import com.Quizz.Quizz.DTO.*;
import com.Quizz.Quizz.service.QuizService;
import org.hibernate.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/start/{userId}")
    public StartQuizResponseDTO startQuiz(@PathVariable Long userId) {
        Long sessionId = quizService.StartQuiz(userId);

        return new StartQuizResponseDTO(
                sessionId,
                "Quiz Started Successfully"
        );
    }

    @GetMapping("/question/{sessionId}")
    public ResponseEntity<Object> getNewQuestion(@PathVariable Long sessionId) {

        QuestionResponseDTO dto = quizService.getNewQuestion(sessionId);
        if (dto == null) {
            return ResponseEntity.ok(
                    new QuizStatusResponseDTO(true, "Quiz completed. Fetch result.")
            );
        }
        return ResponseEntity.ok(dto);
    }


    @PostMapping("/submit")
    public ResponseEntity<String> submitAnswer(
            @RequestBody SubmitAnswerRequestDTO requestDTO
    ) {
        String result = quizService.submitAnswer(requestDTO);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/result/{sessionid}")
    public ResponseEntity<ResultDTO> result(@PathVariable Long sessionid){
        ResultDTO resultDTO= quizService.result(sessionid);

        return ResponseEntity.ok(resultDTO);
    }
}

