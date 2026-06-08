package com.example.configchallenge;

import com.example.configchallenge.runner.AppRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ConfigchallengeApplication {

	public static void main(String[] args) {

		var context = SpringApplication.run(ConfigchallengeApplication.class, args);

		AppRunner appRunner = context.getBean(AppRunner.class);
		appRunner.run();

	}

}
