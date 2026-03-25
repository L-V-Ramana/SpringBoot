package com.example.Student;

import com.example.Student.Model.Student;
import com.example.Student.Repo.StudentReposority;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentApplication implements CommandLineRunner {


	public static void main(String[] args) {
		SpringApplication.run(StudentApplication.class, args);
	}
	@Autowired
	private StudentReposority repo;


	@Override
	public void run(String... args) throws Exception {
		Student s1=new Student();
		s1.setName("teja");
		s1.setStream("ece");
		repo.save(s1);

		Student s2=new Student();
		s2.setName("Wish");
		s2.setStream("eee");
		repo.save(s2);

	}
}
