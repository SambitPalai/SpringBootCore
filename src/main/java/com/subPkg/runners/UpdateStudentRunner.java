package com.subPkg.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.subPkg.entities.Student;
import com.subPkg.services.StudentService;

// @Component
public class UpdateStudentRunner implements CommandLineRunner{

	@Autowired 
	private StudentService studentService;

	@Override
	public void run(String... args) throws Exception {
		Student student = new Student(1,"Max",12,42,"CUTTAK");
		String response = studentService.update(student);
		System.out.println("------------------"+response);
	}

}
