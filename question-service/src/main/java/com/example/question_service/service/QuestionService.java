package com.example.question_service.service;

import com.example.question_service.dto.QuestionDTO;
import com.example.question_service.entity.QuestionResponse;
import com.example.question_service.entity.Questions;
import com.example.question_service.repo.QuestionsRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionsRepository questionsRepository;

    @Autowired
    ModelMapper modelMapper;

    public Questions convertToEntity(QuestionDTO questionDTO) {
        return modelMapper.map(questionDTO, Questions.class);
    }

    public QuestionDTO convertToDTO(Questions questions) {
        return modelMapper.map(questions, QuestionDTO.class);
    }

    public List<Questions> getAllQuestions() {
        return questionsRepository.findAll();
    }

    public List<Questions> getQuestionsByCategory(String category) {
        return questionsRepository.findByCategory(category);


    }

    public String saveAllQuestions(List<Questions> questions) {
        questionsRepository.saveAll(questions);
        return "Successfully saved " + questions.size() + " questions.";
    }

    public ResponseEntity<List<QuestionDTO>> getQuestionsById(List<Integer> questionIds) {
//        List<QuestionDTO> questionDTOS = questionsRepository.findAllById(questionIds)
//                .stream()
//                .map(question -> modelMapper.map(question, QuestionDTO.class))
//                .toList();
        List<QuestionDTO> questionDTOS = new ArrayList<>();

        for (Integer id : questionIds) {
            Questions question = questionsRepository.findById(id).orElse(null);
            if (question != null)
                questionDTOS.add(convertToDTO(question));
        }

        return new ResponseEntity<>(questionDTOS, HttpStatus.OK);
    }

    public ResponseEntity<List<Integer>> getQuestionForQuiz(String category, int limit) {
        List<Integer> questionIds = questionsRepository.findByRandomQuestionByCategory(category, limit);
        return new ResponseEntity<>(questionIds, HttpStatus.OK);

    }

    public ResponseEntity<Integer> getScore(List<QuestionResponse> questionResponses) {
        int score = 0;
        for (QuestionResponse qr : questionResponses) {
            Questions question = questionsRepository.findById(qr.getQuestionId()).orElse(null);
            if (question != null && question.getCorrectAnswer().equalsIgnoreCase(qr.getGivenAnswer())) {
                score++;
            }
        }
        return new ResponseEntity<>(score, HttpStatus.OK);
    }
}
