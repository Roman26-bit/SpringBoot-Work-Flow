package spring.boot.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import spring.boot.dto.StudentRequestDTO;
import spring.boot.dto.StudentResponseDTO;
import spring.boot.security.JwtUtil;
import spring.boot.services.StudentService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controller.class)
@AutoConfigureMockMvc(addFilters = false)
class controllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private JwtUtil jwtUtil;

    @MockBean
    private StudentService studentService;

    @Test
    void getAllStudentsTest() throws Exception {

        when(studentService.getAllStudent()).thenReturn(List.of());

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk());
    }

    @Test
    void createStudentTest() throws Exception {

        StudentRequestDTO dto = new StudentRequestDTO();
        dto.setUsn("1RR23MC028");
        dto.setPassword("CHAITHU");
        dto.setName("CHAITHRA");
        dto.setDepartment("CS");
        dto.setRole("ADMIN");
        dto.setSection('B');
        dto.setMarks(90);

        when(studentService.addStudent(any()))
                .thenReturn(new StudentResponseDTO());

        mockMvc.perform(post("/api/student/create")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    public void getStudentByIdTest() throws Exception {

        StudentResponseDTO responseDTO = new StudentResponseDTO();
        when(studentService.getStudentById(1)).thenReturn(responseDTO);
        mockMvc.perform(get("/api/student/1"))
                .andExpect(status().isOk());
    }

    @Test
    public void deleteStudentByIdTest() throws Exception {
        mockMvc.perform(delete("/api/student/1"))
                .andExpect(status().isOk());
    }
}
