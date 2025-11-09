package com.example.sms.model;

import javax.persistence.*;

@Entity @Table(name = "courses")
public class Course {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "course_id")
  private Long id;

  @Column(name = "course_name", nullable = false)
  private String name;

  @Column(name = "duration")
  private String duration;

  public Course() {}
  public Course(String name, String duration) { this.name = name; this.duration = duration; }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getDuration() { return duration; }
  public void setDuration(String duration) { this.duration = duration; }
}
