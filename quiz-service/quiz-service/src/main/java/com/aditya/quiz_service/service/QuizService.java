package com.aditya.quiz_service.service;

import com.aditya.quiz_service.model.QuestionWrapper;
import com.aditya.quiz_service.model.Response;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class QuizService {
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
    }
}
