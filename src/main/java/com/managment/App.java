package com.managment;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import org.hibernate.Transaction;

public class App 
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What you want to do ?\n 1.Create Student \n 2.Read Student Data \n 3. Update data \n 4.Delete Student ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        try {
            SessionFactory factory = new Configuration().configure().buildSessionFactory();
            Session session = factory.openSession();
            Transaction transaction = session.beginTransaction();
            if (choice == 1) {
                System.out.println("Enter Name : ");
                String name = scanner.nextLine();
                System.out.println("Enter Email : ");
                String email = scanner.nextLine();
                System.out.println("Enter age : ");
                int age = scanner.nextInt();
                scanner.nextLine();
                Student student = new Student(name, email, age);
                session.persist(student);
                System.out.println("Student created successfully. ");
            }
            else if (choice == 2){
                System.out.println("Enter the id : ");
                long id = scanner.nextLong();
                scanner.nextLine();
                Student student = session.find(Student.class, id);
                if (student != null) {
                    System.out.println(student);
                } else {
                    System.out.println("Student not found!");
                }
            }
            else if (choice == 3) {
                System.out.println("Enter the id : ");
                long id = scanner.nextLong();
                scanner.nextLine();
                System.out.println("Enter Name : ");
                String name = scanner.nextLine();
                System.out.println("Enter Email : ");
                String email = scanner.nextLine();
                System.out.println("Enter age : ");
                int age = scanner.nextInt();
                scanner.nextLine();
                Student student = new Student(name, email, age);
                student.setId(id);
                Student student2 = session.merge(student);
                System.out.println("Updtaed Successfully .");
            }
            else {
                System.out.println("Enter the id : ");
                long id = scanner.nextLong();
                scanner.nextLine();
                Student student = session.find(Student.class, id);
                session.remove(student);
                System.out.println("Deleted Successfully.");
            }
            transaction.commit();
            session.close();
            factory.close();
        }
        catch ( Exception e) {
            System.out.println("An error occured as : " + e);
        }
        
    }
}
