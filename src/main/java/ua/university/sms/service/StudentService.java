package ua.university.sms.service;

import ua.university.sms.model.dto.StudentRequest;
import ua.university.sms.model.dto.StudentResponse;
import ua.university.sms.model.entity.StudentStatus;

import java.util.List;

public interface StudentService {
    StudentResponse createStudent(StudentRequest request);
    StudentResponse getStudentById(Long id);
    List<StudentResponse> getAllStudents(String status, Integer year, String query);
    StudentResponse updateStudent(Long id, StudentRequest request);
    void deleteStudent(Long id);
    List<StudentResponse> getStudentsWithUnpaidCourses();
    List<StudentResponse> getTopStudents(int limit);
}
