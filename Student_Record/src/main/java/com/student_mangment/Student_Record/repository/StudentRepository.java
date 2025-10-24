package com.student_mangment.Student_Record.repository;

import com.student_mangment.Student_Record.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student , Long> {

}
