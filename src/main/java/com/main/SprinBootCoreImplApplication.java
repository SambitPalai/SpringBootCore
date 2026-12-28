package com.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.subPkg")
@EntityScan(basePackages = "com.subPkg.entities")
@EnableJpaRepositories(basePackages = "com.subPkg.repositories")
public class SprinBootCoreImplApplication {

	public static void main(String[] args) {
		SpringApplication.run(SprinBootCoreImplApplication.class, args);
	}

}
	