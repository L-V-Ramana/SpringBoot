package com.ramana.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ramana.model.Quiz;

public interface QuizDao extends JpaRepository<Quiz, Integer> {

}
