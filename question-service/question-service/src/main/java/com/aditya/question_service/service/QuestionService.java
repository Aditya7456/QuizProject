package com.aditya.question_service.service;

import com.aditya.question_service.QuestionServiceApplication;
import com.aditya.question_service.dao.QuestionDao;
import com.aditya.question_service.model.Question;
import com.aditya.question_service.model.QuestionWrapper;
import com.aditya.question_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try{
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try{
            return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
            questionDao.save(question);
            return new ResponseEntity<>("success",HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer numQuestions) {
            return new ResponseEntity<>(questionDao.findRandomQuestionsByCategory(category,numQuestions),HttpStatus.OK);

    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsById(List<Integer> questionIds) {
            List<QuestionWrapper> wrappers = new ArrayList<>();
            List<Question> questions = new ArrayList<>();

            for(Integer id: questionIds){
                questions.add(questionDao.findById(id).get());
            }

            for(Question q : questions){
                QuestionWrapper wrapper = new QuestionWrapper();
                wrapper.setId(q.getId());
                wrapper.setQuestionTitle(q.getQuestionTitle());
                wrapper.setOption1(q.getOption1());
                wrapper.setOption2(q.getOption2());
                wrapper.setOption3(q.getOption3());
                wrapper.setOption4(q.getOption4());

                wrappers.add(wrapper);
            }

            return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int score = 0;
        // iterating over the responses send by quiz services
        for(Response res:responses){
            // got the first question from first response
            Question ques = questionDao.findById(res.getId()).get();
            if(ques.getRightAnswer().equals(res.getResponse())){
                score++;
            }
        }
        System.out.println(responses.size());
        return new ResponseEntity<>(score,HttpStatus.OK);
    }
}
