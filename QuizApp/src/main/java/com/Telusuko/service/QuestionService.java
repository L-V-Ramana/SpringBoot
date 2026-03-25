package com.Telusuko.service;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.Telusuko.DAO.QuestionDao;
import com.Telusuko.model.Question;

@Service

public class QuestionService {
	@Autowired
	QuestionDao questionDao;
	
	

	public ResponseEntity< List<Question>> getAllQuestion() {
		return new ResponseEntity<List<Question>>(questionDao.findAll(), HttpStatus.OK); 
	}
	
	public ResponseEntity<String> addQuestion(@RequestBody Question question){
		 questionDao.save(question);
		return new ResponseEntity<String>("success", HttpStatus.OK);
		
	}

	public ResponseEntity<Question> getQuestionById(int id) {
		try {
				return new ResponseEntity<Question>(questionDao.findById(id).get(),HttpStatus.OK);
		}catch(Exception e){
			e.printStackTrace();
		}
		return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	}

	public ResponseEntity<List<Question >> findByCategory(String category) {
		return new ResponseEntity<List<Question>> (questionDao.findByCategory(category), HttpStatus.OK);
		
	}

	public ResponseEntity<String> updateQuestion(int id, Question question) {
		
		  Optional<Question> que = questionDao.findById(id);
		  if(que.isPresent()) {
			  Question q = que.get();
			  q.setCategory(question.getCategory());
			  q.setDifficultyLevel(question.getDifficultyLevel());
			  q.setOption1(question.getOption1());
			  
			 return new ResponseEntity<String>("created", HttpStatus.CREATED);
			  
		  }
		  else {
			  return new ResponseEntity<String>("no user",HttpStatus.NOT_FOUND);
		  }
		
	}
	
	

}
