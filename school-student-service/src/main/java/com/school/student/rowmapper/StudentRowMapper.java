package com.school.student.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.school.student.domain.Student;

public class StudentRowMapper implements RowMapper<Student>{

	@Override
	public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
		var student=new Student();
		student.setStudentId(rs.getInt("student_id"));
		student.setFirstName(rs.getString("first_name"));
		student.setMiddleName(rs.getString("middle_name"));
		student.setLastName(rs.getString("last_name"));
		student.setGender(rs.getString("gender"));
		student.setDob(rs.getDate("dob").toLocalDate());
		return student;
	}

}
