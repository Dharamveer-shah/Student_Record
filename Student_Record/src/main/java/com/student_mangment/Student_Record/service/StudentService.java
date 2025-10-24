package com.student_mangment.Student_Record.service;

import com.student_mangment.Student_Record.model.Student;
import com.student_mangment.Student_Record.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService {
    public StudentRepository studentRepository;
    public StudentService(StudentRepository repository){
        studentRepository=repository;
    }
    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }
    public Student getStudentById(Long id){
        return studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student not find"));
    }
    public void saveStudent(Student student){
        studentRepository.save(student);
    }
    public void deleteById(Long id){
        studentRepository.deleteById(id);
    }
}
