package com.example.sms.service;

import com.example.sms.dao.CourseDAO;
import com.example.sms.dao.StudentDAO;
import com.example.sms.model.Course;
import com.example.sms.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

  @Autowired private StudentDAO studentDAO;
  @Autowired private CourseDAO courseDAO;

  @Override public Long addStudent(String name) {
    return studentDAO.save(new Student(name));
  }

  @Override public void assignCourse(Long studentId, Long courseId) {
    Student s = studentDAO.findById(studentId);
    Course c = courseDAO.findById(courseId);
    if (s == null || c == null) throw new IllegalArgumentException("Student/Course not found");
    s.setCourse(c);
    studentDAO.update(s);
  }

  @Override public void updateName(Long id, String newName) {
    Student s = studentDAO.findById(id);
    if (s == null) throw new IllegalArgumentException("Student not found");
    s.setName(newName);
    studentDAO.update(s);
  }

  @Override public void deleteStudent(Long id) { studentDAO.delete(id); }

  @Override public List<Student> listAll() { return studentDAO.findAll(); }

  @Override public Student get(Long id) { return studentDAO.findById(id); }
}
