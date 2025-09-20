package org.example.demo.controller;

import org.example.demo.model.Students;
import org.example.demo.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students") // Base path: /students
public class StudentsController {

    private final StudentService service;

    public StudentsController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Students> getAll() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Students getById(@PathVariable int id) {
        return service.getStudent(id);
    }

    @PostMapping
    public void add(@RequestBody Students student) {
        service.addStudent(student);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id, @RequestBody Students student) {
        student.setId(id);
        service.updateStudent(student);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteStudent(id);
    }
}

