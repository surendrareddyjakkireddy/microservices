package com.school.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.coursemapper.CourseMapper;
import com.school.coursemapper.CourseQueryMapper;
import com.school.domain.Enrollment;
import com.school.dto.EnrollmentDto;
import com.school.repository.EnrollmentRepository;

@Service
public class EnrollmentServiceImpl {

	@Autowired
	EnrollmentRepository enrollmentRepository;
	@Autowired
	CourseMapper courseMapper;
	@Autowired
	CourseQueryMapper courseQueryMapper;

	public EnrollmentDto createEnrollment(EnrollmentDto enrollmentDto) {
		Enrollment enrollment = enrollmentRepository.save(courseMapper.mapToEnrollment(enrollmentDto));
		return courseQueryMapper.mapToEnrollmentDto(enrollment);
	}

	public EnrollmentDto updateEnrollment(EnrollmentDto enrollmentDto) {
		Enrollment enrollment = enrollmentRepository.save(courseMapper.mapToEnrollment(enrollmentDto));
		return courseQueryMapper.mapToEnrollmentDto(enrollment);
	}

	public List<EnrollmentDto> findAllEnrollment() {
		return courseQueryMapper.mapToEnrollmentDtos(enrollmentRepository.findAll());

	}
	
}
