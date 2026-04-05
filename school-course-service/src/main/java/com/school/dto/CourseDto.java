package com.school.dto;

public class CourseDto {
	private int courseId;
	private String courseName;
	private String courseDescription;
	private DepartmentDto departmentDto;
	private InstructorDto instructorDto;

	public CourseDto() {

	}

	public CourseDto(int courseId, String courseName, String courseDescription, DepartmentDto departmentDto,
			InstructorDto instructorDto) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.courseDescription = courseDescription;
		this.departmentDto = departmentDto;
		this.instructorDto = instructorDto;
	}

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getCourseDescription() {
		return courseDescription;
	}

	public void setCourseDescription(String courseDescription) {
		this.courseDescription = courseDescription;
	}

	public DepartmentDto getDepartmentDto() {
		return departmentDto;
	}

	public void setDepartmentDto(DepartmentDto departmentDto) {
		this.departmentDto = departmentDto;
	}

	public InstructorDto getInstructorDto() {
		return instructorDto;
	}

	public void setInstructorDto(InstructorDto instructorDto) {
		this.instructorDto = instructorDto;
	}

	@Override
	public String toString() {
		return "CourseDto [courseId=" + courseId + ", courseName=" + courseName + ", courseDescription="
				+ courseDescription + ", departmentDto=" + departmentDto + ", instructorDto=" + instructorDto + "]";
	}
}
