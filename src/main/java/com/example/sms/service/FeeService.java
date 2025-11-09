package com.example.sms.service;

public interface FeeService {
  void pay(Long studentId, double amount);
  void refund(Long studentId, double amount);
}
