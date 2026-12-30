package com.skillroute.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.skillroute.backend")

public class SkillRouteApplication {

	public static void main(String[] args) {
		SpringApplication.run(SkillRouteApplication.class, args);
	}

}
