package com.school.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "department", schema = "course_schema")
public class Department {
	@Id
	@Column(name = "department_id")
	private int departmentId;
	@Column(name = "department_name")
	private String departmentName;

//	@OneToMany(mappedBy = "department", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
//	@JoinColumn(name="course_id")
//	private List<Course> courseList;

	
	public Department(int departmentId, String departmentName) {
		super();
		this.departmentId = departmentId;
		this.departmentName = departmentName;
	}

	public Department() {

	}

	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

}
