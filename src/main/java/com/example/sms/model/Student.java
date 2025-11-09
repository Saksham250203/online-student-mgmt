package com.example.sms.model;

import javax.persistence.*;

@Entity @Table(name = "students")
public class Student {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "student_id")
  private Long id;

  @Column(nullable = false)
  private String name;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "course_id")
  private Course course;

  @Column(nullable = false)
  private double balance = 0.0;

  public Student() {}
  public Student(String name) { this.name = name; }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public Course getCourse() { return course; }
  public void setCourse(Course course) { this.course = course; }
  public double getBalance() { return balance; }
  public void setBalance(double balance) { this.balance = balance; }

  @Override
  public String toString() {
    return String.format("Student{id=%d, name=%s, course=%s, balance=%.2f}",
      id, name, (course != null ? course.getName() : "-"), balance);
  }
}
