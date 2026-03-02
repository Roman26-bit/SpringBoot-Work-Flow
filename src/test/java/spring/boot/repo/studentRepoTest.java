package spring.boot.repo;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import spring.boot.model.Student;
import spring.boot.security.Role;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class studentRepoTest {

    @Autowired
    private studentRepo repo;

    static Student student = new Student();

    @BeforeAll
    public static void init(){
        student.setUsn("1RR23MC028");
        student.setName("CHAITHRA");
        student.setPassword("CHAITHU");
        student.setDepartment("CS");
        student.setRole(Role.STUDENT);
        student.setSection('B');
        student.setMarks(98);

    }

    @Test
    void saveStudentTest() {
        Student saved = repo.save(student);
        assertNotNull(saved.getId());
        assertEquals("CHAITHRA", saved.getName());
    }

    @Test
    void findByUsnTest() {
        repo.save(student);
        Optional<Student> result = repo.findByUsn("1RR23MC028");
        assertTrue(result.isPresent());
        assertEquals("CHAITHRA", result.get().getName());
    }

    @Test
    void findByUsnNotFoundTest() {
        Optional<Student> result = repo.findByUsn("1RR23MC056");
        assertTrue(result.isEmpty());
    }

}


//🔥 What’s Happening Behind the Scenes

//When test runs:

//1️⃣ Spring Boot starts
//2️⃣ Creates H2 DB in memory
//3️⃣ Creates table from Student entity
//4️⃣ Runs test
//5️⃣ Deletes DB after test

//Every test gets a clean database 🧼

//That’s why repository tests are reliable.

//H2 = in-memory DB → disappears after tests.