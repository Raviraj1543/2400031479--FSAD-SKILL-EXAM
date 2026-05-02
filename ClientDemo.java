package com.klef.fsad.exam;

import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Project.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert");
        System.out.println("2. View By ID");
        System.out.print("Enter Choice: ");
        int ch = sc.nextInt();

        if(ch == 1)
        {
            Transaction tx = session.beginTransaction();

            Project p = new Project();

            sc.nextLine();

            System.out.print("Enter Name: ");
            p.setName(sc.nextLine());

            System.out.print("Enter Description: ");
            p.setDescription(sc.nextLine());

            p.setDate(new Date());

            System.out.print("Enter Status: ");
            p.setStatus(sc.nextLine());

            session.save(p);

            tx.commit();

            System.out.println("Inserted Successfully");
        }
        else if(ch == 2)
        {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            Project p = session.get(Project.class, id);

            if(p != null)
            {
                System.out.println("ID = " + p.getId());
                System.out.println("Name = " + p.getName());
                System.out.println("Description = " + p.getDescription());
                System.out.println("Date = " + p.getDate());
                System.out.println("Status = " + p.getStatus());
            }
            else
            {
                System.out.println("Record Not Found");
            }
        }

        session.close();
        sf.close();
        sc.close();
    }
}