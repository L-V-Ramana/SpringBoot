package com.skillhub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.skillhub.Dao.UserDao;
import com.skillhub.model.User;


@Service
public class UserService {
	@Autowired
	UserDao userDao;
	public ResponseEntity<String> addUser( User user){
		userDao.save(user);
		return new ResponseEntity<String>( "success",HttpStatus.OK);
	}
	
	public ResponseEntity<List<User>> getAllusers() {
		
		return new ResponseEntity<>(userDao.findAll(),HttpStatus.OK);
	}

	public ResponseEntity<User> getUserById(int id) {
		
		return null;
	}

}
