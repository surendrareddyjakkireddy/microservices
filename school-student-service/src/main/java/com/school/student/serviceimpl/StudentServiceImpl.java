package com.school.student.serviceimpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.school.student.client.CourseClient;
import com.school.student.domain.Student;
import com.school.student.dto.EnrollmentDto;
import com.school.student.dto.StudentEnrolledDto;
import com.school.student.repository.StudentRepository;
import com.school.student.repository.StudentDao;
import com.school.student.service.EnrollmentService;
import com.school.student.service.StudentService;

import jakarta.websocket.server.PathParam;
import reactor.core.publisher.Flux;

@Service
public class StudentServiceImpl implements StudentService, EnrollmentService, CourseClient {

	@Autowired
	StudentDao studentDao;
	/*
	 * @Autowired StudentRepository studentRepository;
	 */
	//@Autowired
	//RestTemplate restTemplate;
	@Autowired
	CourseClient courseClient;
	
   // @Autowired
	WebClient webClient;

	public StudentServiceImpl(WebClient.Builder webClientBuilder) {
		this.webClient = webClientBuilder.build();
	}

	@Override
	public void createStudent(Student student) {
		studentDao.createStudent(student);
	}

	@Override
	public void updateStudent(Student student) {
		studentDao.updateStudent(student);
	}

	@Override
	public Student findById(int studentId) {
		return studentDao.findById(studentId);
	}

	@Override
	public List<Student> findAll() {
		return studentDao.findAll();
	}

	@Override
	public void deleteStudent(int studentId) {
		studentDao.deleteStudent(studentId);
	}

	/*
	 * @Override public List<Student> searchQuery(String searchText){ return
	 * studentRepository.searchQuery(searchText); }
	 */
	/*
	 * @Override public void createEnrollment(StudentEnrolledDto studentEnrolledDto)
	 * { HttpHeaders headers = new HttpHeaders();
	 * headers.setContentType(MediaType.APPLICATION_JSON); HttpEntity<EnrollmentDto>
	 * requestEntity = new HttpEntity<>(mapToEnrollmentDto(studentEnrolledDto),
	 * headers);
	 * 
	 * restTemplate.postForEntity(
	 * "http://localhost:8084/school/api/course/createEnrollment", requestEntity,
	 * EnrollmentDto.class); // return responseEntity.getBody(); }
	 */

	public EnrollmentDto mapToEnrollmentDto(StudentEnrolledDto studentEnrolledDto) {
		EnrollmentDto enrollmentDto = new EnrollmentDto();
		enrollmentDto.setEnrollmentId(generateFourDigitInteger());
		enrollmentDto.setStudentId(studentEnrolledDto.getStudentId());
		enrollmentDto.setCourseDtos(studentEnrolledDto.getCourseDto());
		enrollmentDto.setEnrollmentDate(LocalDate.now());
		return enrollmentDto;
	}

	public int generateFourDigitInteger() {
		Random random = new Random();
		int min = 1000;
		int max = 9999;
		return random.nextInt(max - min + 1) + min;
	}

	@Override
	public List<EnrollmentDto> findAllEnrollment() {

		return courseClient.findAllEnrollment();
	}

	public Flux<EnrollmentDto> findAllEnrollments() {
		return webClient.get().uri("/school/api/course/findAllEnrollment").retrieve().bodyToFlux(EnrollmentDto.class);
	}
}
