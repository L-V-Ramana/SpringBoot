package com.example.Student.Repo;

import com.example.Student.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentReposority extends JpaRepository <Student,
        Integer>{
}
