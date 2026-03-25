package com.ramana.service;

import java.util.List;

import org.apache.hc.core5.http.HttpStatus;
import org.apache.http.protocol.HTTP;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ramana.dao.QuizDao;
import com.ramana.feing.QuizInterface;
import com.ramana.model.Quiz;

@Service
public class QuizService {
	
	@Autowired
	QuizInterface quizInterface;
	@Autowired
	QuizDao quizDao;
	public ResponseEntity<String> createQuiz(String category, int noOfQues, String title) {
		  List<Integer> questions = quizInterface.createQuiz(category, noOfQues).getBody();
		  Quiz quiz = new Quiz();
		  quiz.setTitle(title);
		  quiz.setQuestionsNos(questions);
		  quizDao.save(quiz);
		return new ResponseEntity<String>("success", org.springframework.http.HttpStatus.CREATED);
	}

}
