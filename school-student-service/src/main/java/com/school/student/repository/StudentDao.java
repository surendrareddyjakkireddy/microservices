package com.school.student.repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

import com.school.student.domain.Student;
import com.school.student.rowmapper.StudentRowMapper;

@Repository
public class StudentDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	public void createStudent(Student student) {
		String create = "INSERT INTO STUDENT_SCHEMA.STUDENT VALUES(?,?,?,?,?,?)";
		jdbcTemplate.update(create, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setInt(1, student.getStudentId());
				ps.setString(2, student.getFirstName());
				ps.setString(3, student.getMiddleName());
				ps.setString(4, student.getLastName());
				ps.setString(5, student.getGender());
				ps.setDate(6, Date.valueOf(student.getDob()));
			}
		});
	}

	public void updateStudent(Student student) {
		String update = "UPDATE FROM STUDENT_SCHEMA.STUDENT SET FIRST_NAME=?,MIDDLE_NAME=?,LAST_NAME=?,GENDER=?,DOB=? WHERE STUDENT_ID=?";
		;
		jdbcTemplate.update(update, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {

				ps.setString(1, student.getFirstName());
				ps.setString(2, student.getMiddleName());
				ps.setString(3, student.getLastName());
				ps.setString(4, student.getGender());
				ps.setDate(5,Date.valueOf(student.getDob()));
				ps.setInt(6, student.getStudentId());
			}
		});
	}

	public Student findById(int studentId) {
		String findById = "SELECT * FROM STUDENT_SCHEMA.STUDENT WHERE STUDENT_ID";
		return jdbcTemplate.query(findById, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setInt(1, studentId);
			}
		}, new StudentRowMapper()).stream().findFirst().get();
	}

	public List<Student> findAll() {
		String findAll = "SELECT * FROM STUDENT_SCHEMA.STUDENT";
		return jdbcTemplate.query(findAll, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
			}
		}, new StudentRowMapper());
	}

	public void deleteStudent(int studentId) {
		String delete = "DELETE FROM STUDENT_SCHEMA.STUDENT WHERE STUDENT_ID=?";
		jdbcTemplate.update(delete, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setInt(1, studentId);
			}
		});

	}

}
