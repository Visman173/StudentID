package com.example.studentsId.Repository;

import com.example.studentsId.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {




    Student findByname(String name);
}
