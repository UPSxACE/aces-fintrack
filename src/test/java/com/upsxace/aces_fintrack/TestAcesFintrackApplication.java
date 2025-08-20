package com.upsxace.aces_fintrack;

import org.springframework.boot.SpringApplication;

public class TestAcesFintrackApplication {

	public static void main(String[] args) {
		SpringApplication.from(AcesFintrackApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
