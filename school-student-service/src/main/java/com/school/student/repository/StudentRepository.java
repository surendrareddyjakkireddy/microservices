package com.school.student.repository;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.school.student.domain.Student;

import jakarta.websocket.server.PathParam;

@Repository
public interface StudentRepository //extends JpaRepository<Student, Integer>  
{

	
	/*
	 * @Query("SELECT s FROM Student s WHERE s.firstName LIKE %:query% OR s.lastName LIKE %:query% OR "
	 * + "s.middleName LIKE %:query% OR s.gender LIKE %:query%") List<Student>
	 * searchQuery(@PathParam("query") String query);
	 */
}
