package com.school.student.dto;

import java.time.LocalDate;

public class EnrollmentDto {
	private int enrollmentId;
	private LocalDate enrollmentDate;
	private int studentId;

	private CourseDto courseDto;

	public EnrollmentDto() {

	}

	public EnrollmentDto(int enrollmentId, LocalDate enrollmentDate, int studentId, CourseDto courseDto) {
		super();
		this.enrollmentId = enrollmentId;
		this.enrollmentDate = enrollmentDate;
		this.studentId = studentId;
		this.courseDto = courseDto;
	}

	public int getEnrollmentId() {
		return enrollmentId;
	}

	public void setEnrollmentId(int enrollmentId) {
		this.enrollmentId = enrollmentId;
	}

	public LocalDate getEnrollmentDate() {
		return enrollmentDate;
	}

	public void setEnrollmentDate(LocalDate enrollmentDate) {
		this.enrollmentDate = enrollmentDate;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public CourseDto getCourseDto() {
		return courseDto;
	}

	public void setCourseDtos(CourseDto courseDto) {
		this.courseDto = courseDto;
	}

}
