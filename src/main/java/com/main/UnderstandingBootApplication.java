package com.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.subPkg")
public class UnderstandingBootApplication {

public static void main(String[] args) {
		SpringApplication.run(UnderstandingBootApplication.class, args);
	}

}
