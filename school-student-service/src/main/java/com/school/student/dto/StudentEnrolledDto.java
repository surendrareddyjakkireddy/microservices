package com.school.student.dto;

public class StudentEnrolledDto {
	private int studentId;
	private CourseDto courseDto;

	public StudentEnrolledDto() {

	}

	public StudentEnrolledDto(int studentId, CourseDto courseDto) {
		super();
		this.studentId = studentId;
		this.courseDto = courseDto;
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

	public void setCourseDto(CourseDto courseDto) {
		this.courseDto = courseDto;
	}
}
