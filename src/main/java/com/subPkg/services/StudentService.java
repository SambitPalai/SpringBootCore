package com.subPkg.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.subPkg.entities.Student;

@Service
public interface StudentService {
	Student saveStudentService(Student student);
	String update(Student student);
	String readStudent(Integer id);
	void studentDataDumpingService();
	List<Student> getStudentPage(int pageNum , int pageSize);
}
