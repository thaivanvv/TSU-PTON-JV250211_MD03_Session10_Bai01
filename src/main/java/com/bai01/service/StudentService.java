package com.bai01.service;

import com.bai01.dto.request.StudentRequestDto;
import com.bai01.model.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAllStudents();
    boolean addStudent(StudentRequestDto student);
    boolean updateStudent(StudentRequestDto student);
    boolean deleteStudent(long id);
    StudentRequestDto findStudentById(long id);
}
