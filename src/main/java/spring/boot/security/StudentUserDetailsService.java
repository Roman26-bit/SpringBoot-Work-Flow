package spring.boot.security;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import spring.boot.model.Student;
import spring.boot.repo.studentRepo;


@Service
@AllArgsConstructor
public class StudentUserDetailsService implements UserDetailsService {

    private final studentRepo repo;
    @Override
    public UserDetails loadUserByUsername(String usn)
            throws UsernameNotFoundException {
        Student student = repo.findByUsn(usn)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Student not found"));
        return new StudentUserDetails(student);
    }
}


