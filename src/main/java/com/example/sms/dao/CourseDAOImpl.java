package com.example.sms.dao;

import com.example.sms.model.Course;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;   // <-- add
import java.util.List;

@Repository
@Transactional(readOnly = true)  // <-- add (class-wide, read-only by default)
public class CourseDAOImpl implements CourseDAO {

  @Autowired private SessionFactory sessionFactory;
  private Session session(){ return sessionFactory.getCurrentSession(); }

  @Override @Transactional(readOnly = false)  // writes need RW tx
  public Long save(Course c){ return (Long) session().save(c); }

  @Override
  public Course findById(Long id){ return session().get(Course.class,id); }

  @Override @SuppressWarnings("unchecked")
  public List<Course> findAll(){ return session().createQuery("from Course").list(); }
}
