package com.practise.quiz_service.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class QuestionResponse {
    private int questionId;
    private String givenAnswer;

}
