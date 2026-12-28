package com.subPkg.serviceImpl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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

	
	@Transactional
	@Override
	public void studentDataDumpingService() {
		Random random = new Random();
		long numberOfStudent = studentRepository.count();
		List<Student> student = new LinkedList<Student>();
		if(numberOfStudent >= 200) {
			return;
		}
		long required = 200-numberOfStudent;
		
		for(int i = 1 ; i<=required ; i++) {
			Student s = new Student(null , "S_NAME" + random.nextInt(1000) , random.nextInt(21,30) , random.nextInt(0,100), "ADDRESS" + UUID.randomUUID().toString().substring(0,11));
			student.add(s);
		}
		
		studentRepository.saveAll(student);  //Batch Processing
	}
	
	
	@Override
	public List<Student> getStudentPage(int pageNum, int pageSize) {
		Pageable pageable = PageRequest.of(pageNum, pageSize);
	    Page<Student> pageStudent = studentRepository.findAll(pageable);
		return pageStudent.getContent();
	}
	
}
