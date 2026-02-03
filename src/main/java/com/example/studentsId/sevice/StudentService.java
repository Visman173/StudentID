package com.example.studentsId.sevice;

import com.example.studentsId.Repository.StudentRepository;
import com.example.studentsId.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository sr;

    public List<Student> getStudent() {
        return sr.findAll();
    }

    public Student addStudent(Student s) {
        return sr.save(s);
    }

    public String delStudent(Long id) {
        sr.deleteById(id);
        return "delete success";
    }

    public Optional<Student> getstud(Long id) {
       return sr.findById(id);
    }


    public Student studname(String name) {
        return sr.findByname(name);
    }

    public Student updatestudent(Long id, Student stu) {
        Optional<Student> s = sr.findById(id);

        if (s.isPresent()) {
            Student student = s.get();
            student.setName(stu.getName());
            student.setMark(stu.getMark());
            student.setGarde(stu.getGarde());
            return sr.save(student);

        }
        return null;
    }
}
