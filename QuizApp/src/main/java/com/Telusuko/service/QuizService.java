package com.Telusuko.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.Telusuko.DAO.QuestionDao;
import com.Telusuko.DAO.QuizDao;
import com.Telusuko.model.Question;
import com.Telusuko.model.Quiz;
import com.Telusuko.model.QuizWrapper;
import com.Telusuko.model.Response;

@Service
public class QuizService {
	
	@Autowired
	QuestionDao questionDao;
	
	
	@Autowired
	QuizDao quizDao;

	public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
		List<Question> questions = questionDao.findRandomQuestionsByCategory(numQ,category);
		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestions(questions);
		 quizDao.save(quiz);
		
		return new ResponseEntity<String>("success",HttpStatus.CREATED);
	}

	public ResponseEntity<List<QuizWrapper>> getQuiz(int id) {
		Optional<Quiz> quizFromDb = quizDao.findById(id);
		List<Question> quiz = quizFromDb.get().getQuestions();
		List<QuizWrapper> quizToClient = new ArrayList();
		
		for(Question q  : quiz) {
			QuizWrapper qtoc = new QuizWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(),q.getOption2(), q.getOption3(), q.getOption4());
			quizToClient.add(qtoc);
		}
		
		
		
		return new ResponseEntity<List<QuizWrapper>>(quizToClient,HttpStatus.OK);
	}

	public ResponseEntity<Integer> submitQuiz(int quizId, List<Response> responses) {
		Optional<Quiz> quizFromDb = quizDao.findById(quizId);
		Quiz q = quizFromDb.get();
		List<Question> q1 = q.getQuestions();
		int i=0;
		int score=0;
		for(Response res:responses) {
			
			if (q1.get(i).getRightAnswer().equals(res.getResponse())) {
				
				i++;
				score++;
			}
			else {
				i++;
			}
		}
		return new ResponseEntity<Integer>(score,HttpStatus.OK);
	}
}
