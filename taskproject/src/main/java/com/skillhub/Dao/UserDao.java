package com.skillhub.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillhub.model.User;

public interface UserDao extends JpaRepository<User, Integer>{

}
