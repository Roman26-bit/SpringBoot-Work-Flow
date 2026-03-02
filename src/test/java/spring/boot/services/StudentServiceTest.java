package spring.boot.services;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import spring.boot.dto.StudentRequestDTO;
import spring.boot.dto.StudentResponseDTO;
import spring.boot.mapper.StudentMapper;
import spring.boot.model.Student;
import spring.boot.repo.studentRepo;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Optional;


@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock
    private studentRepo repo;
    @Mock
    private StudentMapper mapper;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private StudentService studentService;

     StudentRequestDTO requestDTO = new StudentRequestDTO();
     StudentResponseDTO responseDTO = new StudentResponseDTO();
     Student student = new Student();

    @BeforeAll
    public static void BeforeAll(){
        System.out.println("@BeforeAll");
    }

    @BeforeEach
    public void BeforeEach(){
        System.out.println("@BeforeEach");
    }

    @AfterAll
    public static void AfterAll(){
        System.out.println("@AfterAll");
    }

    @AfterEach
    public  void AfterEach(){
        System.out.println("@AfterAll");
    }



    @Test
    public void addStudentShouldAddStudentSuccessfully(){

        requestDTO.setPassword("hi");
        student.setName("Chaithra");
        Mockito.when(mapper.toEntity(requestDTO)).thenReturn(student);
        Mockito.when(passwordEncoder.encode("hi")).thenReturn("obito");
        Mockito.when(repo.save(student)).thenReturn(student);
        Mockito.when(mapper.toResponseDTO(student)).thenReturn(responseDTO);
        StudentResponseDTO result = studentService.addStudent(requestDTO);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(responseDTO.getName(),result.getName());
    }


    @Test
    public void getStudentByIdTesting(){
        Mockito.when(repo.findById(1)).thenReturn(Optional.of(student));
        Mockito.when(mapper.toResponseDTO(student)).thenReturn(responseDTO);
        studentService.getStudentById(1);
    }

    @Test
    public void deleteStudentTesting(){
        Mockito.when(repo.findById(1)).thenReturn(Optional.of(student));
        Mockito.doNothing().when(repo).delete(student);

        studentService.deletestudent(1);
        Mockito.verify(repo,Mockito.times(1)).delete(student);
    }

    @Test
    public  void PrivateMethodPTesting() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validate = StudentService.class.getDeclaredMethod("validateName", String.class);
        validate.setAccessible(true);
        Boolean name = (Boolean) validate.invoke(studentService,"mad");
        Assertions.assertTrue(name);
    }

    @Test
    public  void PrivateMethodNTesting() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validate = StudentService.class.getDeclaredMethod("validateName", String.class);
        validate.setAccessible(true);
        Boolean name = (Boolean) validate.invoke(studentService,"");
        Assertions.assertFalse(name);
    }


    @Test
    public void addStudentExceptionTest(){

        requestDTO.setPassword("hi");
        requestDTO.setName("");


        Mockito.when(mapper.toEntity(requestDTO)).thenReturn(student);

        Mockito.when(passwordEncoder.encode("hi")).thenReturn("obito");
//        Assertions.assertThrows(RuntimeException.class,()->{studentService.addStudent(requestDTO);});

        RuntimeException runtimeException =  Assertions.assertThrows(RuntimeException.class,()->{studentService.addStudent(requestDTO);});
        Assertions.assertEquals("provide the user name",runtimeException.getMessage());
    }

}


































