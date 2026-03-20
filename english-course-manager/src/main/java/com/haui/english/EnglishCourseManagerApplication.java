package com.haui.english;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan("com/haui/english/model")
@EnableJpaRepositories("com/haui/english/repository")
@SpringBootApplication
public class EnglishCourseManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(EnglishCourseManagerApplication.class, args);
	}

}
