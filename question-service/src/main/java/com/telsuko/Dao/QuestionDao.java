package com.telsuko.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.telsuko.model.Question;

public interface QuestionDao extends JpaRepository<Question,Integer> {
	
	public List<Question> findByCategory();
	 
	 @Query(value="select id from question q where q.category=:category order by RANDOM() LIMIT:no",nativeQuery = false)
	 public List<Integer> getRandomQuestionByCat(String category, int no);
}
