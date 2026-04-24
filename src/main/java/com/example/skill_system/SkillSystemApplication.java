package com.example.skill_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SkillSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(SkillSystemApplication.class, args);
	}

}
