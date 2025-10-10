package com.practise.quiz_service.controller;


import com.practise.quiz_service.dto.QuizDTO;
import com.practise.quiz_service.entity.QuestionResponse;
import com.practise.quiz_service.entity.Quiz;
import com.practise.quiz_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @GetMapping("/home")
    public String home() {
        return "Welcome to the Quiz Service";
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Quiz>> getAllQuizzes() {
        return quizService.getAll();
    }

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO quizDTO) {
        return quizService.createQuiz(quizDTO.getTitle(), quizDTO.getNumberOfQuestions(),
                quizDTO.getCategoryName());
    }

    @GetMapping("/{quizId}/questions")
    public ResponseEntity<?> getAllQuestionsByQuizId(@PathVariable int quizId) {
        return quizService.getAllQuestionsByQuizId(quizId);
    }

    @PostMapping("/submit/{quizId}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int quizId,@RequestBody List<QuestionResponse> responses) {
        return quizService.submitQuiz(quizId,responses);
    }
}
