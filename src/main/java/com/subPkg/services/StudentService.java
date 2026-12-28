package com.subPkg.services;

import org.springframework.stereotype.Service;

import com.subPkg.entities.Student;

@Service
public interface StudentService {
	Student saveStudentService(Student student);
	String update(Student student);
	String readStudent(Integer id);
}
