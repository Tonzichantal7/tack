package org.example.servicecontroler.Controllers;

import org.example.servicecontroler.model.Student;
import org.example.servicecontroler.service.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class studentControler {

    @Autowired
    private StudentServices service;

    // POST - Create
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }

    // GET - Read all
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // GET - Read by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    // PUT - Update
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    // DELETE - Delete
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.deleteStudent(id);
        return service.isStudentExist(id) ? "Student not found" : "Student deleted successfully";
    }

    // GET - Search by name
    @GetMapping("/search")
    public List<Student> searchStudent(@RequestParam String name) {
        List<Student> student = service.searchStudent(name);
        return student;
    }

    // DELETE - Delete all
    @DeleteMapping
    public String deleteAllStudents() {
        service.deleteAllStudents();
        return "All students deleted successfully";
    }
}