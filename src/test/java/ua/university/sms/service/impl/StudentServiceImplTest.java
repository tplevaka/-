package ua.university.sms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import ua.university.sms.model.dto.StudentRequest;
import ua.university.sms.model.dto.StudentResponse;
import ua.university.sms.model.entity.StudentStatus;
import ua.university.sms.service.StudentService;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({StudentServiceImpl.class})
class StudentServiceImplTest {

    private final StudentService studentService;

    StudentServiceImplTest(StudentService studentService) {
        this.studentService = studentService;
    }

    @BeforeEach
    void setUp() {
    }

    @Test
    void shouldCreateAndRetrieveStudent() {
        StudentRequest request = new StudentRequest();
        request.setFirstName("Anna");
        request.setLastName("Ivanova");
        request.setEmail("anna.ivanova@example.com");
        request.setStatus(StudentStatus.ACTIVE);
        request.setYear(2);

        StudentResponse response = studentService.createStudent(request);

        assertThat(response).isNotNull();
        assertThat(response.getId()).isNotNull();
        assertThat(response.getEmail()).isEqualTo("anna.ivanova@example.com");

        StudentResponse loaded = studentService.getStudentById(response.getId());
        assertThat(loaded.getFirstName()).isEqualTo("Anna");
    }
}
