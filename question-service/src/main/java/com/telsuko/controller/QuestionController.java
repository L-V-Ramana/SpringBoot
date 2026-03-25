package com.telsuko.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.telsuko.dto.QuestionWrapper;
import com.telsuko.dto.Response;
import com.telsuko.model.Question;
import com.telsuko.service.QuestionService;

@RestController
@RequestMapping("question")
public class QuestionController {
		
		@Autowired
		QuestionService questionService;
		@PostMapping("add")
		public ResponseEntity<String> addQuestions(@RequestBody Question question){
		return questionService.addQuestions(question);
	}
		
		@GetMapping("getAllQuestions")
		public ResponseEntity<List<Question>> getAllQuestions(){
			return questionService.getAllQuestions();
		}
		
		@GetMapping("get/{category}")
		public ResponseEntity<List<Question>> getQuestionByCat(@PathVariable("category")String category){
			return questionService.getQuestionByCat();
		}
		
		@GetMapping("create/{category}/{no}")
		public ResponseEntity<List<Integer>> createQuiz(@RequestParam String category,@RequestParam int no){
			return questionService.createQuiz(category,no);
		}
		
		@PostMapping("getQuestion")
		public ResponseEntity<List<QuestionWrapper>> getQuestionsById(@RequestParam List<Integer>questionIds){
			return questionService.getQuestionById(questionIds);
		}
		
		@PostMapping("getScore")
		public ResponseEntity<Integer> validateQuiz(@RequestBody List<Response> response){
			return questionService.validateQuiz(response);
		}
}
