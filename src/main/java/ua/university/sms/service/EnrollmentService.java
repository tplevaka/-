package ua.university.sms.service;

import ua.university.sms.model.dto.EnrollmentRequest;
import ua.university.sms.model.dto.EnrollmentResponse;

import java.util.List;

public interface EnrollmentService {
    EnrollmentResponse createEnrollment(EnrollmentRequest request);
    EnrollmentResponse getEnrollmentById(Long id);
    List<EnrollmentResponse> getAllEnrollments();
    EnrollmentResponse updateEnrollment(Long id, EnrollmentRequest request);
    void deleteEnrollment(Long id);
    Double calculateAverageGpaByCourse(Long courseId);
    Double calculateAverageGpaBySemester(String semester);
}
