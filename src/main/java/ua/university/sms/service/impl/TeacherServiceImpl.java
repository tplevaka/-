package ua.university.sms.service.impl;

import org.springframework.stereotype.Service;
import ua.university.sms.exception.ResourceNotFoundException;
import ua.university.sms.model.dto.TeacherRequest;
import ua.university.sms.model.dto.TeacherResponse;
import ua.university.sms.model.entity.Teacher;
import ua.university.sms.repository.TeacherRepository;
import ua.university.sms.service.TeacherService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public TeacherResponse createTeacher(TeacherRequest request) {
        Teacher teacher = new Teacher(request.getFirstName(), request.getLastName(), request.getEmail(), request.getDepartment());
        return toResponse(teacherRepository.save(teacher));
    }

    @Override
    public TeacherResponse getTeacherById(Long id) {
        return toResponse(teacherRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id " + id)));
    }

    @Override
    public List<TeacherResponse> getAllTeachers(String department) {
        List<Teacher> teachers = department != null ? teacherRepository.findByDepartmentContainingIgnoreCase(department) : teacherRepository.findAll();
        return teachers.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public TeacherResponse updateTeacher(Long id, TeacherRequest request) {
        Teacher teacher = teacherRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id " + id));
        teacher.setFirstName(request.getFirstName());
        teacher.setLastName(request.getLastName());
        teacher.setEmail(request.getEmail());
        teacher.setDepartment(request.getDepartment());
        return toResponse(teacherRepository.save(teacher));
    }

    @Override
    public void deleteTeacher(Long id) {
        Teacher teacher = teacherRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id " + id));
        teacherRepository.delete(teacher);
    }

    private TeacherResponse toResponse(Teacher teacher) {
        TeacherResponse response = new TeacherResponse();
        response.setId(teacher.getId());
        response.setFirstName(teacher.getFirstName());
        response.setLastName(teacher.getLastName());
        response.setEmail(teacher.getEmail());
        response.setDepartment(teacher.getDepartment());
        return response;
    }
}
