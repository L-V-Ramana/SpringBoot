package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.StudentRepo.StudententRepo;
import com.spring.model.Student;

@RestController

public class StudentController {
	
	@Autowired
	StudententRepo studentrepo;
	
	@PostMapping(value="api/student")
	public void saveStudent(@RequestBody Student student) {
		studentrepo.save(student);
		System.out.println(student);
	}
}
