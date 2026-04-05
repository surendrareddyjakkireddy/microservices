# microservices
       # microservices-project
                 +----------------------+
                 |  Eureka Server       |
                 | (Service Registry)   |
                 +----------+-----------+
                            |
        -----------------------------------------
        |                                       |
+----------------------+         +----------------------+
| Student Service      |         | Course Service       |
| (Eureka Client)      |         | (Eureka Client)      |
+----------------------+         +----------------------+
**school-student-service Http methods** 
PUT
/api/student/updateStudent

POST
/api/student/createStudent

GET
/api/student/getFlux

GET
/api/student/getEnrollment

GET
/api/student/findById

GET
/api/student/findAll

DELETE
/api/student/delete

**school-course-service Http methods**
PUT
/api/course/update

PUT
/api/course/updateEnrolment

POST
/api/course/create

POST
/api/course/createEnrollment

GET
/api/course/findById

GET
/api/course/findAll

GET
/api/course/findAllEnrollment

DELETE
/api/course/delete

**Fuctionality**
Below is an explanation of the purpose for each endpoint in the **Student Service** and **Course Service**.

## Student Service Endpoints
=> Update an existing student’s details (e.g., name, email, address, status). The request contains the student ID and the new data.
=> Register a new student in the system. The request body provides student information (name, email, date of birth, etc.). Returns the created student with a unique ID. 
=> Provide a reactive stream (Flux) of student data. Used for real‑time or event‑driven scenarios, such as a live dashboard that shows new registrations as they happen. 
=> Retrieve all courses that a specific student is enrolled in. The student ID is passed as a query or path parameter. Returns a list of courses or enrollment details. 
=> Fetch the complete profile of a single student using its ID.
=> List all students, typically with pagination and sorting support. Useful for administrative views or batch processing. 
=> Remove a student from the system. The student ID is provided. May also trigger cleanup of enrollment records in the Course Service (via inter‑service communication).

## Course Service Endpoints
=> Modify details of an existing course (e.g., title, credits, capacity, instructor). Requires the course ID and the fields to be updated. 
=> Change an existing enrollment record – for example, update a student’s grade, change enrollment status (e.g., from “enrolled” to “completed” or “dropped”), or modify enrollment metadata. 
=> Add a new course to the catalog. The request body contains course code, title, credits, maximum capacity, etc. Returns the created course with its ID. 
=> Enroll a student into a course. The request provides student ID and course ID. The service checks availability, validates that the student exists (possibly by calling Student Service via Eureka), and creates the enrollment if capacity permits. 
=> Retrieve detailed information about a single course using its ID. 
=> List all available courses, with optional filters (e.g., by instructor, credit range) and pagination. 
=> Return all enrollment records. Can be filtered by course ID or student ID (query parameters). Returns enrollment details such as student ID, course ID, enrollment date, grade, and status. 
=> Remove a course from the system. The course ID is required. The operation typically fails if the course still has active enrollments (or forces deletion with a cleanup policy). 

## Role of Eureka Server
Both services act as **Eureka Clients** and register themselves with the **Eureka Server** (Service Registry). This allows:
- **Dynamic discovery** – Student Service can call Course Service using its logical service name (e.g., `COURSE-SERVICE`) without hardcoding IP addresses or ports.
