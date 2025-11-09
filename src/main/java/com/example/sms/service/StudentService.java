package com.example.sms.service;

import com.example.sms.model.Student;
import java.util.List;

public interface StudentService {
  Long addStudent(String name);
  void assignCourse(Long studentId, Long courseId);
  void updateName(Long studentId, String newName);
  void deleteStudent(Long studentId);
  List<Student> listAll();
  Student get(Long id);
}
