package spring.boot.services;

import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import spring.boot.dto.*;
import spring.boot.exception.StudentNotFoundException;
import spring.boot.mapper.StudentMapper;
import spring.boot.model.Student;
import spring.boot.repo.studentRepo;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class StudentService {

    private studentRepo repo;
    private StudentMapper mapper;
    private PasswordEncoder passwordEncoder;

    @PreAuthorize("hasRole('ADMIN')")
    public StudentResponseDTO addStudent(StudentRequestDTO dto) {
        Student student = mapper.toEntity(dto);
        student.setPassword(passwordEncoder.encode(dto.getPassword()));
        if(validateName(student.getName())){
            Student saved = repo.save(student);
            return mapper.toResponseDTO(saved);
        }else {
            throw new RuntimeException("provide the user name");
        }
    }

    private boolean validateName(String name){
        return name != null && !name.isEmpty();
    }


    @PreAuthorize("hasRole('ADMIN')")
    public List<StudentResponseDTO> getAllStudent() {
        return repo.findAll()
                .stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @PostAuthorize("hasRole('ADMIN') OR returnObject.usn == authentication.name")
    public StudentResponseDTO getStudentById(int id) {
        Student student = repo.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));
        return mapper.toResponseDTO(student);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deletestudent(int id) {
        Student student = repo.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));
        repo.delete(student);
    }

}
