package com.hrushant.github_actions_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GithubActionsDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(GithubActionsDemoApplication.class, args);
		System.out.println("Server is running on 8080");
	}

}
