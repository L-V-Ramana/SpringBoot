package com.example.Student.Controller;

import com.example.Student.Model.Student;
import com.example.Student.Repo.StudentReposority;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Student")
public class Controller {
    @Autowired
    private StudentReposority r;

    @GetMapping
    public List<Student> getALl(){

        return r.findAll();

    }

    @PostMapping
    public ResponseEntity<Student> postStudent(@RequestBody Student s){
             Student s1 ;
                return ResponseEntity.ok(r.save(s));
    }

    @GetMapping("{id}")
    public ResponseEntity<Student> getById(@PathVariable int id) {
        Student s1 = r.findById(id).orElse(null);
        return ResponseEntity.ok(s1);
    }

    @PutMapping("{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id ,@RequestBody Student s){

       Student s1 =   r.findById(id).orElse(null);
       s1.setName(s.getName());
       s1.setStream(s.getStream());
       r.save(s1);
       return ResponseEntity.ok(s1);

    }

    @DeleteMapping("{id}")
    public HttpStatus deleteEmp(@PathVariable int id)
    {
        r.deleteById(id);
        return HttpStatus.NO_CONTENT;
    }

}
