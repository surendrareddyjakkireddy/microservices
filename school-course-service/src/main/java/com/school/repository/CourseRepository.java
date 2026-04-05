package com.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.school.domain.Course;

public interface CourseRepository extends JpaRepository<Course, Integer>{

}
