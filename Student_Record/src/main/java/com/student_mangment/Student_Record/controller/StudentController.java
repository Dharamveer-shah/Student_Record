package com.student_mangment.Student_Record.controller;

import com.student_mangment.Student_Record.model.Student;
import com.student_mangment.Student_Record.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {
    public StudentService studentService;
    public StudentController(StudentService service){
        studentService = service;
    }
    @GetMapping("/")
    public String welcome(Model model){
        model.addAttribute("students" ,studentService.getAllStudent());
        return "index";
    }
    @GetMapping("/new")
    public String newStudent(Model model){
        model.addAttribute("student" ,new Student());
        return "newStudent";
    }
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student){
        studentService.saveStudent(student);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String upateStudentForm(@PathVariable Long id , Model model){
        model.addAttribute("student" , studentService.getStudentById(id));
        return "updateStudent";
    }
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id , @ModelAttribute("student") Student student){
        Student s =studentService.getStudentById(id);
        s.setName(student.getName());
        s.setAge(student.getAge());
        s.setEmail(student.getEmail());
        studentService.saveStudent(student);
        return "redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String deleteById(@PathVariable Long id){
        studentService.deleteById(id);
        return "redirect:/";
    }
}
