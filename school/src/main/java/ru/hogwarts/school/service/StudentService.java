package ru.hogwarts.school.service;



import org.springframework.web.multipart.MultipartFile;
import ru.hogwarts.school.model.Avatar;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;

import java.io.IOException;
import java.util.Collection;

public interface StudentService {
    Student addStudent(Student student);
    Student findStudent(long id);
    Student editStudent(Student student);
    void deleteStudent(long id);
    Collection<Student>findByAge(int age);
    Faculty getStudentFaculty(Long studentId);

    void uploadAvatar(Long id, MultipartFile avatar)throws IOException;
    Avatar findAvatar(Long id);

}
