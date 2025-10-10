package com.example.question_service.repo;

import com.example.question_service.entity.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionsRepository extends JpaRepository<Questions, Integer> {
    List<Questions> findByCategory(String category);

    @Query(value = "SELECT q.id FROM Questions q WHERE q.category =:category ORDER BY RANDOM() LIMIT :limit", nativeQuery = true)
    List<Integer> findByRandomQuestionByCategory(String category, int limit);

}
