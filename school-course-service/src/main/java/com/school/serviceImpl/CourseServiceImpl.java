package com.school.serviceImpl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.controller.CourseController;
import com.school.coursemapper.CourseMapper;
import com.school.coursemapper.CourseQueryMapper;
import com.school.domain.Course;
import com.school.domain.Enrollment;
import com.school.dto.CourseDto;
import com.school.dto.EnrollmentDto;
import com.school.repository.CourseRepository;
import com.school.repository.EnrollmentRepository;
import com.school.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService {

	Logger logger = LoggerFactory.getLogger(CourseServiceImpl.class);

	@Autowired
	CourseRepository courseRepository;
	@Autowired
	CourseMapper courseMapper;
	@Autowired
	EnrollmentRepository enrollmentRepository;
	@Autowired
	CourseQueryMapper courseQueryMapper;

	@Override
	public CourseDto create(CourseDto courseDto) {
		Course course = courseRepository.save(courseMapper.mapToCourse(courseDto));
		logger.warn("CourseServiceImpl -create()--->", courseDto.toString());
		return courseQueryMapper.mapToCourseDto(course);
	}

	@Override
	public CourseDto update(CourseDto courseDto) {
		Course course = courseRepository.save(courseMapper.mapToCourse(courseDto));
		return courseQueryMapper.mapToCourseDto(course);
	}

	@Override
	public CourseDto findById(int courseId) {
		/*
		 * var course = new Course(); Optional<Course> studentOptional =
		 * courseRepository.findById(courseId); if (studentOptional.isPresent()) {
		 * course = studentOptional.get(); } else { throw new RuntimeException(); }
		 * return course;
		 */
		Course course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Entity not found"));
		var courseDto = courseQueryMapper.mapToCourseDto(course);
		logger.info("CourseServiceImpl -findById()--->" + courseDto);
		return courseDto;
	}

	@Override
	public List<CourseDto> findAll() {
		return courseQueryMapper.mapToCourseDtos(courseRepository.findAll());
	}

	@Override
	public void delete(int courseId) {
		courseRepository.deleteById(courseId);
	}

	@Override
	public EnrollmentDto createEnrollment(Enrollment enrollment) {

		return courseQueryMapper.mapToEnrollmentDto(enrollment);
	}
}
