package com.skillhub.controll;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillhub.model.User;
import com.skillhub.service.UserService;

@RestController
@RequestMapping(value="user")
public class UserController {
	@Autowired
	UserService userService;
	@PostMapping("add")
	public ResponseEntity<String> addUser(@RequestBody User user){
		return userService.addUser(user);
	}
	@GetMapping(value="/all")
	public ResponseEntity<List<User>> getUsers(){
		return userService.getAllusers();
	}

}
