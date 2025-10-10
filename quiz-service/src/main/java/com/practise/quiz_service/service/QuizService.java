package com.practise.quiz_service.service;


import com.practise.quiz_service.dto.QuestionDTO;
import com.practise.quiz_service.entity.QuestionResponse;
import com.practise.quiz_service.entity.Quiz;
import com.practise.quiz_service.feign.questionInterface;
import com.practise.quiz_service.repo.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    QuizRepository quizRepository;

    @Autowired
    questionInterface questionInterface;

    public  ResponseEntity<List<Quiz>> getAll(){
        List<Quiz> quizzes = quizRepository.findAll();
        if (quizzes.isEmpty()) {
            return new ResponseEntity(new ArrayList<Quiz>(), HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(quizzes);
    }

    public ResponseEntity<String> createQuiz(String title, int noOfQuestions, String category) {

        List<Integer> questions = questionInterface.getQuestionForQuiz(category, noOfQuestions).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);

        quizRepository.save(quiz);
        return ResponseEntity.ok("Quiz created successfully with ID: " + quiz.getId());
    }

    public ResponseEntity<?> getAllQuestionsByQuizId(int quizId) {
        Quiz quiz = quizRepository.findById(quizId).orElse(null);

        if (quiz == null) {
            return new ResponseEntity("Quiz not found with ID: " + quizId, HttpStatus.NOT_FOUND);
        }

        List<Integer> questionIds = quiz.getQuestionIds();
        if (questionIds.isEmpty()) {
            return new ResponseEntity("No questions found for Quiz ID: " + quizId, HttpStatus.NOT_FOUND);
        }

        ResponseEntity<List<QuestionDTO>> questionDTOResponse = questionInterface.getQuestionsFromId(questionIds);
        return questionDTOResponse;

    }

    public ResponseEntity<Integer> submitQuiz(int quizId, List<QuestionResponse> questionResponses) {
        ResponseEntity<Integer> score = questionInterface.getScore(questionResponses);
        return score;

    }


}
