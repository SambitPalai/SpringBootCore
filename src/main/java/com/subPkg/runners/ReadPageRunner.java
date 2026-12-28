package com.subPkg.runners;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.subPkg.entities.Student;
import com.subPkg.services.StudentService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ReadPageRunner implements CommandLineRunner {
	private final StudentService studentService ;
		
	@Override
	public void run(String... args) throws Exception {
		List<Student> student = studentService.getStudentPage(1, 20);
		for(Student s : student) {
			System.out.println(s);
		}
	}
}
