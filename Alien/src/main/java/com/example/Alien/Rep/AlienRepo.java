package com.example.Alien.Rep;

import com.example.Alien.model.Alien;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlienRepo extends JpaRepository<Alien,Integer> {

}
