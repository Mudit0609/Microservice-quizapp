package com.practise.quiz_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class QuizDTO {
    String categoryName;
    Integer numberOfQuestions;
    String title;
}
