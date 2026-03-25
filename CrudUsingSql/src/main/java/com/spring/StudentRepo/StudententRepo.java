package com.spring.StudentRepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.spring.model.Student;

public interface StudententRepo extends JpaRepository<Student,Long>{

}
