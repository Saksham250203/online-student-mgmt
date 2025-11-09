package com.example.sms.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "payments")
public class Payment {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "payment_id")
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "student_id")
  private Student student;

  @Column(nullable = false)
  private double amount;

  @Column(nullable = false)
  private LocalDateTime dateTime = LocalDateTime.now();

  public Payment() {}
  public Payment(Student s, double amount) { this.student = s; this.amount = amount; }

  public Long getId() { return id; }
  public Student getStudent() { return student; }
  public void setStudent(Student student) { this.student = student; }
  public double getAmount() { return amount; }
  public void setAmount(double amount) { this.amount = amount; }
  public LocalDateTime getDateTime() { return dateTime; }
  public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
}
