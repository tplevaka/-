package ua.university.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ua.university.sms.model.entity.Enrollment;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudentId(Long studentId);
    List<Enrollment> findByCourseId(Long courseId);
    List<Enrollment> findByPaidFalse();

    @Query("select avg(e.grade) from Enrollment e where e.course.id = :courseId and e.grade is not null")
    Double findAverageGradeByCourseId(@Param("courseId") Long courseId);

    @Query("select avg(e.grade) from Enrollment e where e.semester = :semester and e.grade is not null")
    Double findAverageGradeBySemester(@Param("semester") String semester);
}
