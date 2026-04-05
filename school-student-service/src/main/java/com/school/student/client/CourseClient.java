package com.school.student.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

import com.school.student.dto.EnrollmentDto;
@Component
@FeignClient(name="school-student-service",url="http://localhost:8085/school/api/course")
public interface CourseClient {
	@GetMapping("/findAllEnrollment")
	public List<EnrollmentDto> findAllEnrollment();
}
