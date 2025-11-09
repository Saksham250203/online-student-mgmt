package com.example.sms.dao;

import com.example.sms.model.Payment;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;  // <-- add

@Repository
@Transactional(readOnly = true)  // <-- add
public class PaymentDAOImpl implements PaymentDAO {
  @Autowired private SessionFactory sessionFactory;
  private Session session(){ return sessionFactory.getCurrentSession(); }

  @Override @Transactional(readOnly = false)
  public Long save(Payment p){ return (Long) session().save(p); }
}
