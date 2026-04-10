package com.example.demo.controller;
import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){this.service=service;}

    @GetMapping
    public List<Student> getAll(){return service.getAllStudents();}

    @PostMapping
    public Student add(@RequestBody Student s){return service.saveStudent(s);}

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id,@RequestBody Student s){
        return service.updateStudent(id,s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){service.deleteStudent(id);}
}