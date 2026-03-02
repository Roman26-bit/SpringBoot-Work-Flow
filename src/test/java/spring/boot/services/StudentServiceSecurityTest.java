package spring.boot.services;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.beans.factory.annotation.Autowired;
import spring.boot.dto.StudentRequestDTO;
import spring.boot.model.Student;
import spring.boot.repo.studentRepo;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
class StudentServiceSecurityTest {

    @Autowired
    private StudentService studentService;

    @MockBean
    private studentRepo repo;

    Student student = new Student();
    static StudentRequestDTO request = new StudentRequestDTO();

    @BeforeAll
    public static void init (){
        request.setUsn("1RR23MC028");
        request.setPassword("CHAITHU");
        request.setName("CHAITHRA");
        request.setDepartment("CS");
        request.setRole("STUDENT");
        request.setSection('A');
        request.setMarks(98);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void adminAddStudent(){
        when(repo.save(any())).thenReturn(new Student());
        assertDoesNotThrow(()->studentService.addStudent(request));
    }

    @Test
    @WithMockUser(roles = "STUDENT")
    public void studentAddStudent(){
        assertThrows(Exception.class,()->studentService.addStudent(request));
    }

    @Test
    public void noLogin(){
        assertThrows(Exception.class,()->studentService.addStudent(request));
    }

    @Test
    @PostAuthorize("returnObject.usn == authentication.name")
    @WithMockUser(username = "1RR23MC028",roles = "STUDENT")
    public void studentGetOwnDetails(){
        student.setUsn("1RR23MC028");
        when(repo.findById(1)).thenReturn(Optional.of(student));
        assertDoesNotThrow(()->studentService.getStudentById(1));
    }

    @Test
    @PostAuthorize("returnObject.usn == authentication.name")
    @WithMockUser(username = "1RR23MC028",roles = "STUDENT")
    public void studentGetOthersDetails(){
        student.setUsn("1RR23MC056");
        when(repo.findById(1)).thenReturn(Optional.of(student));
        assertThrows(Exception.class,()->studentService.getStudentById(1));
    }
}

