package com.school.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.school.student.domain.Student;
import com.school.student.dto.EnrollmentDto;
import com.school.student.dto.StudentEnrolledDto;
import com.school.student.serviceimpl.StudentServiceImpl;

import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/student")
public class StudentController {

	@Autowired
	StudentServiceImpl studentService;

	@PostMapping("/createStudent")
	public void createStudent(@RequestBody Student student) {
		studentService.createStudent(student);
	}

	@PutMapping("/updateStudent")
	public void updateStudent(@RequestBody Student student) {
		studentService.updateStudent(student);
	}

	@GetMapping("/findById")
	public Student findById(@RequestParam int studentId) {
		return studentService.findById(studentId);
	}

	@GetMapping("/findAll")
	public List<Student> findAll() {
		return studentService.findAll();
	}
	/*
	 * @GetMapping("/searchStudent") public List<Student> searchQuery(String
	 * searchText) { return studentService.searchQuery(searchText); }
	 */

	@DeleteMapping("/delete")
	public void deleteStudent(@RequestParam int studentId) {
		studentService.deleteStudent(studentId);
	}

	@GetMapping("/getEnrollment")
	public List<EnrollmentDto> findAllEnrollment() {
		return studentService.findAllEnrollment();
	}

	@GetMapping("/getFlux")
	public Flux<EnrollmentDto> findAllEnrollments() {
		return studentService.findAllEnrollments();
	}
}
