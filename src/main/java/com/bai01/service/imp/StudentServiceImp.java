package com.bai01.service.imp;

import com.bai01.dto.request.StudentRequestDto;
import com.bai01.model.Student;
import com.bai01.repository.StudentRepository;
import com.bai01.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class StudentServiceImp implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Student> findAllStudents() {
        return studentRepository.getAllStudents();
    }

    @Transactional
    @Override
    public boolean addStudent(StudentRequestDto student) {
        Student s = new Student(null,
                student.getStudentName(),
                student.getEmail(),
                student.getAgeMark(),
                student.isStudying());
        return studentRepository.addStudent(s);
    }

    @Transactional
    @Override
    public boolean updateStudent(StudentRequestDto student) {
        Student s = new Student(
                student.getId(),
                student.getStudentName(),
                student.getEmail(),
                student.getAgeMark(),
                student.isStudying()
        );

        return studentRepository.updateStudent(s);
    }

    @Transactional
    @Override
    public boolean deleteStudent(long id) {
        Student student = studentRepository.findStudentById(id);
        if(!studentRepository.checkStudentIsStudying(student)){
            return studentRepository.deleteStudent(id);
        }

        return false;
    }

    @Override
    public StudentRequestDto findStudentById(long id) {
        Student student = studentRepository.findStudentById(id);
        return new StudentRequestDto(
                student.getId(),
                student.getStudentName(),
                student.getEmail(),
                student.getAgeMark(),
                student.isStudying()
        );
    }
}
