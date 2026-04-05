package com.school.coursemapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.school.domain.Course;
import com.school.domain.Department;
import com.school.domain.Enrollment;
import com.school.domain.Instructor;
import com.school.dto.CourseDto;
import com.school.dto.DepartmentDto;
import com.school.dto.EnrollmentDto;
import com.school.dto.InstructorDto;

@Component
public class CourseMapper {

	public Course mapToCourse(CourseDto courseDto) {
		Course course = new Course();

		// course.setDepartment(mapToDepartment(courseDto.getDepartmentDto()));
		// course.setInstructor(mapToInstructor(courseDto.getInstructorDto()));
		BeanUtils.copyProperties(courseDto, course);
		return course;
	}

	public Department mapToDepartment(DepartmentDto departmentDto) {
		Department department = new Department();
		if (department != null) {
			BeanUtils.copyProperties(departmentDto, department);
		}
		return department;
	}

	public Instructor mapToInstructor(InstructorDto instructorDto) {
		Instructor instructor = new Instructor();
		if (instructorDto != null) {
			BeanUtils.copyProperties(instructorDto, instructor);
		}
		return instructor;
	}

	public Enrollment mapToEnrollment(EnrollmentDto enrollmentDto) {
		Enrollment enrollment = new Enrollment();
		BeanUtils.copyProperties(enrollmentDto, enrollment);
		enrollment.setCourse(mapToCourse(enrollmentDto.getCourseDto()));
		return enrollment;
	}

	public List<Course> mapToCourses(List<CourseDto> courseDtos) {
		return courseDtos.stream().map(courseDto -> mapToCourse(courseDto)).collect(Collectors.toList());
	}
}
