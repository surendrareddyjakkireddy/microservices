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
public class CourseQueryMapper {

	public CourseDto mapToCourseDto(Course course) {
		CourseDto courseDto = new CourseDto();

		courseDto.setDepartmentDto(mapToDepartmentDto(course.getDepartment()));
		courseDto.setInstructorDto(mapToInstructorDto(course.getInstructor()));
		BeanUtils.copyProperties(course, courseDto);
		return courseDto;

	}

	public DepartmentDto mapToDepartmentDto(Department department) {
		DepartmentDto departmentDto = new DepartmentDto();
		BeanUtils.copyProperties(department, departmentDto);
		return departmentDto;
	}

	public InstructorDto mapToInstructorDto(Instructor instructor) {
		InstructorDto instructorDto = new InstructorDto();
		BeanUtils.copyProperties(instructor, instructorDto);
		return instructorDto;
	}

	public EnrollmentDto mapToEnrollmentDto(Enrollment enrollment) {
		EnrollmentDto enrollmentDto = new EnrollmentDto();
		BeanUtils.copyProperties(enrollment, enrollmentDto);
		enrollmentDto.setCourseDto(mapToCourseDto(enrollment.getCourse()));
		return enrollmentDto;
	}

	public List<CourseDto> mapToCourseDtos(List<Course> courses) {
		return courses.stream().map(course -> mapToCourseDto(course)).collect(Collectors.toList());
	}

	public List<EnrollmentDto> mapToEnrollmentDtos(List<Enrollment> enrollments) {
		return enrollments.stream().map(enrollment -> mapToEnrollmentDto(enrollment)).collect(Collectors.toList());
	}
}
