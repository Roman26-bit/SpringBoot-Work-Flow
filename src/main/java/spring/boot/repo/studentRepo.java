package spring.boot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring.boot.model.Student;

import java.util.Optional;

@Repository
public interface studentRepo extends JpaRepository<Student,Integer> {
    Optional<Student> findByUsn(String usn);
}


