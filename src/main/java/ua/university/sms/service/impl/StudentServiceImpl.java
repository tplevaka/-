package ua.university.sms.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.university.sms.exception.ResourceNotFoundException;
import ua.university.sms.model.dto.StudentRequest;
import ua.university.sms.model.dto.StudentResponse;
import ua.university.sms.model.entity.Enrollment;
import ua.university.sms.model.entity.Student;
import ua.university.sms.model.entity.StudentStatus;
import ua.university.sms.repository.EnrollmentRepository;
import ua.university.sms.repository.StudentRepository;
import ua.university.sms.service.StudentService;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;

    public StudentServiceImpl(StudentRepository studentRepository, EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public StudentResponse createStudent(StudentRequest request) {
        Student student = new Student(request.getFirstName(), request.getLastName(), request.getEmail(), request.getStatus(), request.getYear());
        return toResponse(studentRepository.save(student));
    }

    @Override
    public StudentResponse getStudentById(Long id) {
        return toResponse(studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id)));
    }

    @Override
    public List<StudentResponse> getAllStudents(String status, Integer year, String query) {
        List<Student> students;
        if (query != null && !query.isBlank()) {
            students = studentRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(query, query, query);
        } else if (status != null) {
            StudentStatus studentStatus = StudentStatus.valueOf(status.toUpperCase());
            students = studentRepository.findByStatus(studentStatus);
        } else if (year != null) {
            students = studentRepository.findByYear(year);
        } else {
            students = studentRepository.findAll();
        }
        return students.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setStatus(request.getStatus());
        student.setYear(request.getYear());
        return toResponse(studentRepository.save(student));
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
        studentRepository.delete(student);
    }

    @Override
    public List<StudentResponse> getStudentsWithUnpaidCourses() {
        List<Enrollment> enrollments = enrollmentRepository.findByPaidFalse();
        return enrollments.stream()
                .map(Enrollment::getStudent)
                .distinct()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentResponse> getTopStudents(int limit) {
        return studentRepository.findAll().stream()
                .sorted(Comparator.comparingDouble(this::calculateGpa).reversed())
                .limit(limit)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private double calculateGpa(Student student) {
        return student.getEnrollments().stream()
                .map(Enrollment::getGrade)
                .filter(grade -> grade != null)
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    private StudentResponse toResponse(Student student) {
        StudentResponse response = new StudentResponse();
        response.setId(student.getId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setEmail(student.getEmail());
        response.setStatus(student.getStatus());
        response.setYear(student.getYear());
        return response;
    }
}
