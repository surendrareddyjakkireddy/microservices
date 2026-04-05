package com.school.service;

import java.util.List;

import com.school.domain.Enrollment;
import com.school.dto.CourseDto;
import com.school.dto.EnrollmentDto;

public interface CourseService {

	public CourseDto create(CourseDto courseDto);

	public CourseDto update(CourseDto courseDto);

	public CourseDto findById(int courseId);

	public List<CourseDto> findAll();

	public void delete(int courseId);

	public EnrollmentDto createEnrollment(Enrollment enrollment);

}
