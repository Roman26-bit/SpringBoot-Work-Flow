package spring.boot.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentRequestDTO {

    @NotBlank(message = "USN cannot be empty")
    @Size(min = 5, max = 20)
    private String usn;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotBlank(message = "Department cannot be empty")
    private String department;

    @NotNull(message = "Section is required")
    private String password;

    @NotNull(message = "Section is required")
    private Character section;

    @NotBlank
    private String role; //1005

    @Min(0)
    @Max(100)
    private int marks;
}
