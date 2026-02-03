package com.example.studentsId.controller;

import com.example.studentsId.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.studentsId.sevice.StudentService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService ss;

    @GetMapping("/getstudent")
    public List<Student> getStudents(){
        return ss.getStudent();
    }

    @PostMapping("/addstudent")
    public Student addstudent(@RequestBody Student s){
        return ss.addStudent(s);
    }

    @DeleteMapping("/del/{id}")
    public String delStudent(@PathVariable Long id){
        return ss.delStudent(id);
    }

    @GetMapping("/get/{id}")
    public Optional<Student> getstud(@PathVariable Long id){
        return ss.getstud(id);
    }

    @GetMapping("/getname/{name}")
    public Student studname(@PathVariable String name){
        return ss.studname(name);
    }

    @PutMapping("/update/{id}")
    public Student updatestudent (@PathVariable Long id,@RequestBody Student stu){
        return ss.updatestudent(id,stu);
    }

}