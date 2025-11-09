package com.example.sms.dao;

import com.example.sms.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;  // <-- add
import java.util.List;

@Repository
@Transactional(readOnly = true)  // <-- add
public class StudentDAOImpl implements StudentDAO {

  @Autowired private SessionFactory sessionFactory;
  private Session session(){ return sessionFactory.getCurrentSession(); }

  @Override @Transactional(readOnly = false)
  public Long save(Student s){ return (Long) session().save(s); }

  @Override
  public Student findById(Long id){ return session().get(Student.class, id); }

  @Override @SuppressWarnings("unchecked")
  public List<Student> findAll(){ return session().createQuery("from Student").list(); }

  @Override @Transactional(readOnly = false)
  public void update(Student s){ session().update(s); }

  @Override @Transactional(readOnly = false)
  public void delete(Long id){
    Student s = findById(id);
    if (s != null) session().delete(s);
  }
}
