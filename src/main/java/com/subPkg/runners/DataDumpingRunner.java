package com.subPkg.runners;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.subPkg.services.StudentService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class DataDumpingRunner implements CommandLineRunner{
	private final StudentService stu_service ;

	@Override
	public void run(String... args) throws Exception {
		stu_service.studentDataDumpingService();
		
	}
	
	
}