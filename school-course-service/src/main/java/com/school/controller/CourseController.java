package com.school.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.school.dto.CourseDto;
import com.school.dto.EnrollmentDto;
import com.school.serviceImpl.CourseServiceImpl;
import com.school.serviceImpl.EnrollmentServiceImpl;

@RestController
@RequestMapping("/api/course")
public class CourseController {

	Logger logger = LoggerFactory.getLogger(CourseController.class);

	@Autowired
	CourseServiceImpl courseService;
	@Autowired
	EnrollmentServiceImpl enrollmentServiceImpl;

	@PostMapping("/create")
	public CourseDto create(@RequestBody CourseDto courseDto) {
		logger.info("coursecontroller - create()--->", courseDto);
		// System.out.println(courseDto.getCourseId());
		return courseService.create(courseDto);
	}

	@PutMapping("/update")
	public CourseDto update(@RequestBody CourseDto courseDto) {
		return courseService.update(courseDto);
	}

	@GetMapping("/findById")
	public CourseDto findById(@RequestParam int courseId) {
		logger.info("CourseController -findById()--->" + courseId);
		return courseService.findById(courseId);
	}

	@GetMapping("/findAll")
	public List<CourseDto> findAll() {
		return courseService.findAll();
	}

	@DeleteMapping("/delete")
	public void delete(@RequestParam int courseId) {
		courseService.delete(courseId);
	}

	@PostMapping("/createEnrollment")
	public EnrollmentDto createEnrollment(@RequestBody EnrollmentDto enrollmentDto) {
		return enrollmentServiceImpl.createEnrollment(enrollmentDto);
	}

	@PutMapping("/updateEnrolment")
	public EnrollmentDto updateEnrollment(@RequestBody EnrollmentDto enrollmentDto) {
		return enrollmentServiceImpl.updateEnrollment(enrollmentDto);
	}

	@GetMapping("/findAllEnrollment")
	public List<EnrollmentDto> findAllEnrollment() {
		return enrollmentServiceImpl.findAllEnrollment();
	}

}
