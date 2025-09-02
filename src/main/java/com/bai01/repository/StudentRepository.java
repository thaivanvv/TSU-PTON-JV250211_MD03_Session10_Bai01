package com.bai01.repository;

import com.bai01.model.Student;

import java.util.List;

public interface StudentRepository {
    List<Student> getAllStudents();
    boolean addStudent(Student student);
    boolean updateStudent(Student student);
    boolean deleteStudent(long id);
    Student findStudentById(long id);
    boolean checkStudentIsStudying(Student student);
}
