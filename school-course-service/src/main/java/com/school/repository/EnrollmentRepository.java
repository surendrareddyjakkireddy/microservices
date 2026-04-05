package com.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.school.domain.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {

}
