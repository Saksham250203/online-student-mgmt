package com.example.sms;

import com.example.sms.config.AppConfig;
import com.example.sms.model.Course;
import com.example.sms.model.Student;
import com.example.sms.service.FeeService;
import com.example.sms.service.StudentService;
import com.example.sms.dao.CourseDAO;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Scanner;

public class MainApp {
  public static void main(String[] args) {
    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
         Scanner sc = new Scanner(System.in)) {

      StudentService students = ctx.getBean(StudentService.class);
      FeeService fees = ctx.getBean(FeeService.class);
      CourseDAO courses = ctx.getBean(CourseDAO.class);

      if (courses.findAll().isEmpty()) {
        courses.save(new Course("Java Core", "8 weeks"));
        courses.save(new Course("Spring + Hibernate", "10 weeks"));
      }

      while (true) {
        System.out.println("\n=== Online Student Management ===");
        System.out.println("1) Add Student");
        System.out.println("2) Assign Course to Student");
        System.out.println("3) Update Student Name");
        System.out.println("4) Delete Student");
        System.out.println("5) List Students");
        System.out.println("6) Pay Fees");
        System.out.println("7) Refund Fees");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
        int choice = Integer.parseInt(sc.nextLine().trim());

        try {
          switch (choice) {
            case 1:
              System.out.print("Student name: ");
              Long sid = students.addStudent(sc.nextLine().trim());
              System.out.println("Added student with id: " + sid);
              break;
            case 2:
              showCourses(courses.findAll());
              System.out.print("Student id: ");
              Long sId = Long.parseLong(sc.nextLine());
              System.out.print("Course id: ");
              Long cId = Long.parseLong(sc.nextLine());
              students.assignCourse(sId, cId);
              System.out.println("Assigned.");
              break;
            case 3:
              System.out.print("Student id: ");
              Long s3 = Long.parseLong(sc.nextLine());
              System.out.print("New name: ");
              students.updateName(s3, sc.nextLine().trim());
              System.out.println("Updated.");
              break;
            case 4:
              System.out.print("Student id: ");
              Long s4 = Long.parseLong(sc.nextLine());
              students.deleteStudent(s4);
              System.out.println("Deleted.");
              break;
            case 5:
              List<Student> list = students.listAll();
              list.forEach(System.out::println);
              break;
            case 6:
              System.out.print("Student id: ");
              Long sp = Long.parseLong(sc.nextLine());
              System.out.print("Amount: ");
              double ap = Double.parseDouble(sc.nextLine());
              fees.pay(sp, ap);
              System.out.println("Payment successful.");
              break;
            case 7:
              System.out.print("Student id: ");
              Long sr = Long.parseLong(sc.nextLine());
              System.out.print("Amount: ");
              double ar = Double.parseDouble(sc.nextLine());
              fees.refund(sr, ar);
              System.out.println("Refund successful.");
              break;
            case 0:
              return;
            default:
              System.out.println("Invalid option.");
          }
        } catch (Exception e) {
          System.out.println("ERROR: " + e.getMessage());
        }
      }
    }
  }

  private static void showCourses(List<Course> cs) {
    System.out.println("Available courses:");
    cs.forEach(c -> System.out.println(c.getId() + ") " + c.getName() + " (" + c.getDuration() + ")"));
  }
}
