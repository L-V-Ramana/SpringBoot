package com.Telusuko.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Telusuko.model.Question;

public interface QuestionDao extends JpaRepository<Question,Integer> {

	List<Question> findByCategory(String category);
	
	@Query(value="select * from question q where q.category =: category order by RANDOM() LIMIT :numQ" ,nativeQuery = true)
	List<Question> findRandomQuestionsByCategory(int numQ, String category);

}
