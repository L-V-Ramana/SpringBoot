package com.skillhub.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.skillhub.model.Task;

public interface TaskDao extends JpaRepository<Task, Integer> {
	
	@Query(value="select id,task from task t where t.id=:id ",nativeQuery = true)
	List<Task> findByUserId(int userId);

}
