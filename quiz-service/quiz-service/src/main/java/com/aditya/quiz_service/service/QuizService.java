package com.aditya.quiz_service.service;

import com.aditya.quiz_service.dao.QuizDao;
import com.aditya.quiz_service.feign.QuizInterface;
import com.aditya.quiz_service.model.Quiz;
import com.aditya.quiz_service.model.QuizDto;
import com.aditya.quiz_service.model.QuestionWrapper;
import com.aditya.quiz_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuizDao quizDao;

    @Autowired
    private QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category,Integer numQuestions,String title) {
        // need to call question-service to generate quiz by restTemplate
        // call  the generate url - RestTemplate http://localhost:8080/question/generate
        List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQuestions).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("success", HttpStatus.CREATED);

    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Quiz quiz = quizDao.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();

        return quizInterface.getQuestionsById(questionIds);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        return quizInterface.getScore(responses);
    }
}
