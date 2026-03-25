package com.ramana.feing;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.ramana.dto.QuestionWrapper;
import com.ramana.dto.Response;


@FeignClient("QUESTION_SERVICE")
public interface QuizInterface {
	
	@GetMapping("create/{category}/{no}")
	public ResponseEntity<List<Integer>> createQuiz(@RequestParam String category,@RequestParam int no);
	
	@PostMapping("getQuestion")
	public ResponseEntity<List<QuestionWrapper>> getQuestionsById(@RequestParam List<Integer>questionIds);
		
	
	@PostMapping("getScore")
	public ResponseEntity<Integer> validateQuiz(@RequestBody List<Response> response);
}
