package com.example.demo.service;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){this.repo=repo;}

    public List<Student> getAllStudents(){return repo.findAll();}
    public Student saveStudent(Student s){return repo.save(s);}
    public Student updateStudent(Long id, Student s){
        Student ex=repo.findById(id).orElseThrow();
        ex.setName(s.getName());
        ex.setEmail(s.getEmail());
        ex.setCourse(s.getCourse());
        return repo.save(ex);
    }
    public void deleteStudent(Long id){repo.deleteById(id);}
}