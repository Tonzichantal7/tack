package org.example.servicecontroler.service;

import org.example.servicecontroler.Repository.StudentRepository;
import org.example.servicecontroler.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class StudentServices {


    private final StudentRepository studentRepository;
    public StudentServices(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    public Student getStudentById(int id){
        return studentRepository.findById(id);
    }
    public Student addStudent(Student student){
        return studentRepository.save(student);

    }
    public void deleteStudent(int id){
        studentRepository.delete(id);
    }
    public Student updateStudent(int id,Student student){
        return studentRepository.update(id,student);
    }
    public boolean isStudentExist(int id){
        return studentRepository.findById(id)!=null;
    }
    public List<Student> searchStudent(String name){
        List<Student> students = new ArrayList<>();
        for (Student student : studentRepository.findAll()) {
            if(student.getName().contains(name)){
                students.add(student);
            }
        }
        return students;
    }
    public void deleteAllStudents() {
        studentRepository.deleteAll();
    }
    public List<Student> searchStudent(String name) {
        return StudentRepository.searchByName(name);
    }


}

//   private Map<Integer, Student> students = new HashMap<>();
//    private List < Student > students = new ArrayList<>();
//
//    public StudentServices(){
//        students.add(1,new Student("ahmed",23,1));
//        students.add(2,new Student("mohamed",24,2));
//        students.add(3,new Student("salah",25,3));
//
//    }
//
//    public List<Student> getAllStudents(){
//        return students;
//    }
//    public Student getStudentById(int id){
//        return students.get(id);
//    }
//    public void addStudent(Student student){
//        students.add(student.getId(),student);
//    }
//
//
//
//
//}
