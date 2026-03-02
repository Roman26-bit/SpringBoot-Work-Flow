package spring.boot.IntegrationTesting;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import spring.boot.dto.LoginRequestDTO;
import spring.boot.dto.StudentRequestDTO;
import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApplicationIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void fullFlow_shouldWork() throws Exception {

        String baseUrl = "http://localhost:" + port;

        LoginRequestDTO login = new LoginRequestDTO();
        login.setUsn("1RR23MC028");
        login.setPassword("chaithu");
        ResponseEntity<String> loginResponse =
                restTemplate.postForEntity(
                        baseUrl + "/auth/login",
                        login,
                        String.class);
        assertEquals(HttpStatus.OK, loginResponse.getStatusCode());



        String body = loginResponse.getBody();
        String token = objectMapper.readTree(body).get("token").asText();
        assertNotNull(token);



        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);



        StudentRequestDTO dto = new StudentRequestDTO();
        dto.setUsn("1RV21CS001");
        dto.setPassword("123");
        dto.setName("Ravi");
        dto.setDepartment("CS");
        dto.setRole("STUDENT");
        dto.setSection('A');
        dto.setMarks(95);
        HttpEntity<StudentRequestDTO> request =
                new HttpEntity<>(dto, headers);
        ResponseEntity<String> createResponse =
                restTemplate.postForEntity(
                        baseUrl + "/api/student/create",
                        request,
                        String.class);
        assertEquals(HttpStatus.CREATED, createResponse.getStatusCode());



        HttpEntity<Void> getRequest = new HttpEntity<>(headers);
        ResponseEntity<String> getResponse =
                restTemplate.exchange(
                        baseUrl + "/api/students",
                        HttpMethod.GET,
                        getRequest,
                        String.class);
        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
    }
}
