package com.example.Alien;

import com.example.Alien.Rep.AlienRepo;
import com.example.Alien.model.Alien;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AlienApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(AlienApplication.class, args);
	}
	@Autowired
	private AlienRepo ar;
	@Override
	public void run(String... args) throws Exception {
		Alien a1 = new Alien();
		a1.setName("Madhu");
		ar.save(a1);

		Alien a2 = new Alien();
		a2.setName("krishna");
		ar.save(a2);


	}
}
