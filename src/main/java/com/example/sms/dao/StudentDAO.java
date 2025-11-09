package com.example.sms.dao;

import com.example.sms.model.Student;
import java.util.List;

public interface StudentDAO {
  Long save(Student s);
  Student findById(Long id);
  List<Student> findAll();
  void update(Student s);
  void delete(Long id);
}
