package org.example.servicecontroler.Repository;

import org.example.servicecontroler.model.Student;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class StudentRepository {
    private static final Map<Integer, Student> students = new HashMap<>();
    public StudentRepository() {
        students.put(1,new Student("chantal",23,1));
        students.put(2,new Student("alice",24,2));
        students.put(3,new Student("salah",25,3));
        students.put(4,new Student("nadine",26,4));
    }

    public static Student deleteAll() {
        return null;
    }
    public static List<Student> searchByName(String name) {
        return students.values().stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .toList();
    }


    public Student save(Student student){
        students.put(student.getId(),student);
        return student;
    }
    public List<Student> findAll(){
        return List.copyOf(students.values());
    }
    public Student findById(int id){
        return students.get(id);
    }
    public Student update(int id,Student student) {
        if (students.containsKey(id)) {
            Student oldStudent = students.get(id);
            oldStudent.setName(student.getName());
            oldStudent.setAge(student.getAge());
            return oldStudent;
        }
                return student;
    }
    public void delete(int id){
        students.remove(id);
    }
}
