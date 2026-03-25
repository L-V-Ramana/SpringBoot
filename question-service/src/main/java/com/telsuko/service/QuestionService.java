package com.telsuko.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.telsuko.Dao.QuestionDao;
import com.telsuko.dto.QuestionWrapper;
import com.telsuko.dto.Response;
import com.telsuko.model.Question;

@Service
public class QuestionService {
	@Autowired
	QuestionDao questionDao;
	
	
	public ResponseEntity<String> addQuestions(Question question) {
		
		 questionDao.save(question);
		 return new ResponseEntity<String>("success",HttpStatus.OK);
	}
	
	
	public ResponseEntity<List<Question>> getAllQuestions(){
		return new ResponseEntity (questionDao.findAll(),HttpStatus.OK);
	}


	public ResponseEntity<List<Question>> getQuestionByCat() {
		
		return new ResponseEntity<List<Question>>( questionDao.findByCategory(),HttpStatus.OK);
	}


	public ResponseEntity<List<Integer>> createQuiz(String category, int no) {
			return new ResponseEntity<List<Integer>>( questionDao.getRandomQuestionByCat(category,no),HttpStatus.CREATED);
		
	}


	public ResponseEntity<List<QuestionWrapper>> getQuestionById(List<Integer> questionIds) {
			List <QuestionWrapper> wrapperL =  new ArrayList<QuestionWrapper>();
		for(int i : questionIds) {
				Question quest = questionDao.findById(i).get();
				QuestionWrapper qw = new QuestionWrapper();
				qw.setId(quest.getId());
				qw.setQuestionTitle(quest.getQuestionTitle());
				qw.setOption1(quest.getOption1());
				qw.setOption2(quest.getOption2());
				qw.setOption3(quest.getOption3());
				qw.setOption4(quest.getOption4());
				wrapperL.add(qw);
								
			}
		return new ResponseEntity<List<QuestionWrapper>>(wrapperL,HttpStatus.OK);
	}


	public ResponseEntity<Integer> validateQuiz(List<Response> response) {
		
		int right=0;
		
		for(Response r :response) {
		Question q = questionDao.findById(r.getId()).get();		
			if(q.getRightAnswer().equals(r.getResponse())) {
				right++;
			}
		}
		return new ResponseEntity<Integer>(right,HttpStatus.OK);
	}
	
}
