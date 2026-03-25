package com.example.Alien.controller;

import com.example.Alien.Rep.AlienRepo;
import com.example.Alien.exception.Excep;
import com.example.Alien.model.Alien;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alien")
public class AlienController {
    @Autowired
    private AlienRepo ar;
    @GetMapping
    public List<Alien> getAllAliens(){

        return ar.findAll();
    }
    @PostMapping
    public Alien postAlien(@RequestBody Alien alien){

        return ar.save(alien);
    }
    @GetMapping("{id}")
    public ResponseEntity<Alien> getById(@PathVariable int id){

        Alien a = ar.findById(id).orElseThrow(()->new Excep("no such details"));

        return ResponseEntity.ok(a);


    }
    @DeleteMapping("{id}")
    public ResponseEntity<HttpStatus> deleteAlien(@PathVariable int id)
    {
        ar.deleteById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{id}")
    public ResponseEntity<Alien> updateAlien(@PathVariable int id ,@RequestBody Alien alien){

       Alien a = ar.findById(id).orElseThrow(()-> new Excep("no such details"));


      a.setName( alien.getName());
      ar.save(a);

       return ResponseEntity.ok(a);

    }
}
