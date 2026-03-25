package com.Telusuko.DAO;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Telusuko.model.Quiz;

public interface QuizDao extends JpaRepository<Quiz, Integer> {

}
