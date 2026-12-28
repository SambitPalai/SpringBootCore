package com.subPkg.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.subPkg.entities.Student;
import com.subPkg.services.StudentService;

// @Component
public class AddOneStudentRunner implements CommandLineRunner{
	
	@Autowired
	private StudentService studentService;

	@Override
	public void run(String... args) throws Exception{
			Student data = new Student(null,"Arpita",23,76,"BBSR");
			System.out.println("----------- Before saved"+data);
			Student saved = studentService.saveStudentService(data);
			System.out.println("----------- After save"+saved);
	}
	
}
