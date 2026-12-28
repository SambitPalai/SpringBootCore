package com.subPkg.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.subPkg.entities.Student;
import com.subPkg.repositories.StudentRepository;
import com.subPkg.services.StudentService;

import jakarta.transaction.Transactional;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentRepository studentRepository;
	
	@Transactional	
	@Override
	public Student saveStudentService(Student student) {
		Student savedStudent = studentRepository.save(student);
		return savedStudent;
	}

	@Transactional
	@Override
	public String update(Student student) {
		if(studentRepository.existsById(student.getId())) {
			studentRepository.save(student);
			return "--------------------- Student updated : "+student.toString();
		}
		return "------------------------- Student not present with id : "+student.getId();
	}

	@Override
	public String readStudent(Integer id) {
		Optional<Student> optStudent = studentRepository.findById(id);
		if(optStudent.isEmpty()) {
			return "------------------------ Student not present with id: "+id;
		}
		else {
			Student student = optStudent.get();
			return student.toString();
		}
	}
	
}
