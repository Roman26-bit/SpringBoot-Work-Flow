package spring.boot.controller;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring.boot.dto.StudentRequestDTO;
import spring.boot.dto.StudentResponseDTO;
import spring.boot.services.StudentService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api")
public class controller {

    StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<List<StudentResponseDTO>> getAllStudent(){
        return new ResponseEntity<>(studentService.getAllStudent(),HttpStatus.OK);
    }

    @PostMapping("/student/create")
    public ResponseEntity<?> addStudent(@Valid @RequestBody StudentRequestDTO dto){

        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(dto));
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable int id){
        return new ResponseEntity<>(studentService.getStudentById(id), HttpStatus.OK);
    }

    @DeleteMapping("/student/{id}")
    public void deleteStudent(@PathVariable int id){
        studentService.deletestudent(id);
    }

}


