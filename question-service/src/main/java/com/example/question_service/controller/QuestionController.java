package com.example.question_service.controller;


import com.example.question_service.dto.QuestionDTO;
import com.example.question_service.entity.QuestionResponse;
import com.example.question_service.entity.Questions;
import com.example.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/home")
    public String home() {
        return "Welcome to the Question Service";
    }

    @GetMapping("/getAll")
    public List<Questions> getQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("/category/{category}")
    public List<Questions> getQuestionsByCategory(@PathVariable String category) {
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping("/saveAll")
    public String saveAllQuestions(@RequestBody List<Questions> questions) {
        return questionService.saveAllQuestions(questions);
    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionForQuiz(@RequestParam String category,
                                           @RequestParam int limit) {
       return questionService.getQuestionForQuiz(category, limit);
    }

    @PostMapping("/getQuestionsById")
    public ResponseEntity<List<QuestionDTO>> getQuestionsFromId(@RequestBody List<Integer> questionIds) {

        return questionService.getQuestionsById(questionIds);
    }

    @PostMapping("/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<QuestionResponse> questionResponses) {
        return questionService.getScore(questionResponses);
    }


}
