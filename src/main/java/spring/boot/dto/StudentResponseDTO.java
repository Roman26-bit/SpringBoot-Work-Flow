package spring.boot.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentResponseDTO {
    private Integer id;
    private String usn;
    private String name;
    private String department;
    private String password;
    private String role;//1005
    private Character section;
    private int marks;
}
