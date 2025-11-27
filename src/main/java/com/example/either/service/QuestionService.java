package com.example.either.service;

import com.example.either.entity.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.either.repository.QuestionRepository;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;

    public List<Question> findAll() {
        return questionRepository.findAll();
    }


    public Question save(Question q) {
        return questionRepository.save(q);
    }

    public Question findById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));
    }

    // 랜덤 질문
    public Optional<Question> findRandom() {
        List<Question> questions = questionRepository.findAll();
        if (questions.isEmpty()) return Optional.empty();
        int idx = new Random().nextInt(questions.size());
        return Optional.of(questions.get(idx));
    }



}