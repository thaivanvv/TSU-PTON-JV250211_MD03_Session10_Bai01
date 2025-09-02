package com.bai01.controller;

import com.bai01.dto.request.StudentRequestDto;
import com.bai01.model.Student;
import com.bai01.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService studentService;

    @GetMapping
    public String getList(Model model){
        List<Student> students = studentService.findAllStudents();
        model.addAttribute("students", students);
        return "studentList";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id")long id, RedirectAttributes redirectAttributes){
            boolean rs = studentService.deleteStudent(id);
            if(rs){
                redirectAttributes.addFlashAttribute("message","Delete is successful");
            } else {
                redirectAttributes.addFlashAttribute("message","Delete is failed. Student is not studying!");
            }
            return "redirect:/students";
    }

    @GetMapping("/add")
    public String addStudent(Model model){
        model.addAttribute("student", new Student());
        return "addStudent";
    }

    @PostMapping("/add")
    public String addStudent(@Valid @ModelAttribute("student") StudentRequestDto student,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            return "addStudent";
        }

        boolean rs = studentService.addStudent(student);
        if(rs){
            redirectAttributes.addFlashAttribute("message","Add is successful");
            return "redirect:/students";
        }
        return "addStudent";
    }

    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable("id")long id, Model model){
        StudentRequestDto student = studentService.findStudentById(id);
        model.addAttribute("student", student);
        return "editStudent";
    }

    @PostMapping("/edit")
    public String editStudent(@Valid @ModelAttribute("student") StudentRequestDto studentRequestDto,BindingResult bindingResult,RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            return "editStudent";
        }

        boolean rs = studentService.updateStudent(studentRequestDto);
        if(rs){
            redirectAttributes.addFlashAttribute("message","Update is successful");
            return "redirect:/students";
        }

        return "editStudent";
    }
}

