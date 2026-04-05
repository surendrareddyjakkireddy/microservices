package com.school.domain;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "enrollment", schema = "course_schema")
public class Enrollment {
	@Id
	@Column(name = "enrollment_id")
	private int enrollmentId;
	@Column(name = "enrollment_date")
	private LocalDate enrollmentDate;
	@Column(name = "student_id")
	private int studentId;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "course_id")
	private Course course;

	public Enrollment() {

	}

	public Enrollment(int enrollmentId, LocalDate enrollmentDate, int studentId, Course course) {
		super();
		this.enrollmentId = enrollmentId;
		this.enrollmentDate = enrollmentDate;
		this.studentId = studentId;
		this.course = course;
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

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}
}
