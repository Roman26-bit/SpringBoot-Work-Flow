package spring.boot.dto;

import lombok.Data;

@Data
public class LoginRequestDTO {
    private String usn;
    private String password;
}
