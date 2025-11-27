package com.example.either.repository;

import com.example.either.entity.Answer;
import com.example.either.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    long countByQuestionAndAnswerText(Question q, String answerText);
}