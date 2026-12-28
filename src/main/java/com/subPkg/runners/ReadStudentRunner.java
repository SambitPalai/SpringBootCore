package com.subPkg.runners;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.stereotype.Component;

import com.subPkg.entities.Student;
import com.subPkg.repositories.StudentRepository;
import com.subPkg.services.StudentService;


// @Component
public class ReadStudentRunner implements CommandLineRunner{

	@Autowired 
	private StudentService studentService;
	
	@Override
	public void run(String... args) throws Exception {
		String response = studentService.readStudent(1);
		System.out.println(response);
	}

}
