package com.example.sms.service;

import com.example.sms.dao.PaymentDAO;
import com.example.sms.dao.StudentDAO;
import com.example.sms.model.Payment;
import com.example.sms.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FeeServiceImpl implements FeeService {

  @Autowired private StudentDAO studentDAO;
  @Autowired private PaymentDAO paymentDAO;

  @Override @Transactional
  public void pay(Long studentId, double amount) {
    if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
    Student s = studentDAO.findById(studentId);
    if (s == null) throw new IllegalArgumentException("Student not found");
    paymentDAO.save(new Payment(s, amount));
    s.setBalance(Math.max(0, s.getBalance() - amount));
    studentDAO.update(s);
  }

  @Override @Transactional
  public void refund(Long studentId, double amount) {
    if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
    Student s = studentDAO.findById(studentId);
    if (s == null) throw new IllegalArgumentException("Student not found");
    paymentDAO.save(new Payment(s, -amount));
    s.setBalance(s.getBalance() + amount);
    studentDAO.update(s);
  }
}
