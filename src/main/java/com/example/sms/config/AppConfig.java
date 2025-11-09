package com.example.sms.config;

import org.springframework.context.annotation.*;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@ComponentScan(basePackages = "com.example.sms")
@EnableTransactionManagement
public class AppConfig {

  @Bean
  public DataSource dataSource() {
    DriverManagerDataSource ds = new DriverManagerDataSource();
    ds.setDriverClassName("org.h2.Driver");
    ds.setUrl("jdbc:h2:mem:smsdb;DB_CLOSE_DELAY=-1;MODE=MySQL");
    ds.setUsername("sa");
    ds.setPassword("");
    return ds;
  }

  @Bean
  public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
    LocalSessionFactoryBean sf = new LocalSessionFactoryBean();
    sf.setDataSource(dataSource);
    sf.setPackagesToScan("com.example.sms.model");
    Properties props = new Properties();
    props.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
    props.put("hibernate.hbm2ddl.auto", "update");
    props.put("hibernate.show_sql", "true");
    props.put("hibernate.format_sql", "true");
    sf.setHibernateProperties(props);
    return sf;
  }

  @Bean
  public HibernateTransactionManager txManager(org.hibernate.SessionFactory sessionFactory) {
    return new HibernateTransactionManager(sessionFactory);
  }
}
