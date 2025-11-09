package com.example.sms.dao;

import com.example.sms.model.Course;
import java.util.List;

public interface CourseDAO {
  Long save(Course c);
  Course findById(Long id);
  List<Course> findAll();
}
