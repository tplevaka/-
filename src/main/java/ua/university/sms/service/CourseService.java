package ua.university.sms.service;

import ua.university.sms.model.dto.CourseRequest;
import ua.university.sms.model.dto.CourseResponse;

import java.util.List;

public interface CourseService {
    CourseResponse createCourse(CourseRequest request);
    CourseResponse getCourseById(Long id);
    List<CourseResponse> getAllCourses(Long teacherId, Integer credits);
    CourseResponse updateCourse(Long id, CourseRequest request);
    void deleteCourse(Long id);
}
