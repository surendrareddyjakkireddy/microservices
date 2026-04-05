package com.school.student.service;

import java.util.List;

import com.school.student.domain.Student;

public interface StudentService {

	public void createStudent(Student student);

	public void updateStudent(Student student);

	public Student findById(int studentId);

	public List<Student> findAll();

	public void deleteStudent(int studentId);
	
	//public List<Student> searchQuery(String searchText);
}
