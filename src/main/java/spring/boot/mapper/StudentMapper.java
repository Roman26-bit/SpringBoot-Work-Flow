package spring.boot.mapper;

import org.mapstruct.Mapper;
import spring.boot.dto.StudentRequestDTO;
import spring.boot.dto.StudentResponseDTO;
import spring.boot.model.Student;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    Student toEntity(StudentRequestDTO dto);

    StudentResponseDTO toResponseDTO(Student student);
}
