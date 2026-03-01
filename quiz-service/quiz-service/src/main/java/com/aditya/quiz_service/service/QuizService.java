package com.aditya.quiz_service.service;

import com.aditya.quiz_service.dao.QuizDao;
import com.aditya.quiz_service.model.QuizDto;
import com.aditya.quiz_service.model.QuestionWrapper;
import com.aditya.quiz_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class QuizService {

    @Autowired
    public QuizDao quizDao;

    public ResponseEntity<String> createQuiz(String category,Integer numQuestions,String title) {
        // need to call question-service to generate quiz by restTemplate
        // call  the generate url - RestTemplate http://localhost:8080/question/generate
        List<Integer> questions =
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
    }
}
