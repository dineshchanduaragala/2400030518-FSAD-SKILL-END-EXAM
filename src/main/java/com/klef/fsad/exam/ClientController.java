package com.klef.fsad.exam;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientController {
  public static void main(String[] args) {
    ClientController controller = new ClientController();
    controller.addInventory();
    //controller.deleteInventory();
  }
  public void addInventory() {
    Configuration cfg =  new Configuration();
    cfg.configure("hibernate.cfg.xml");
    SessionFactory sf = cfg.buildSessionFactory();
    Session session = sf.openSession();
    Transaction t = session.beginTransaction();
    
    Inventory i = new Inventory();
    i.setName("dinesh");
    i.setDescription("KLU Student");
    i.setDate("02/05/2026");
    i.setStatus(true);
    
    session.persist(i);
    t.commit();
    session.close();
    sf.close();
    }
  public void deleteInventory() {
    Configuration cfg =  new Configuration();
    cfg.configure("hibernate.cfg.xml");
    SessionFactory sf = cfg.buildSessionFactory();
    Session session = sf.openSession();
    Transaction t = session.beginTransaction();
    
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter Student ID to Delete");
    int id=sc.nextInt();
    Inventory i =session.find(Inventory.class, id);
    if(i!=null)
    {
      session.remove(i);
      t.commit();
      System.out.println("Record Deleted Successsfully");
    }
    else
    {
      System.out.println("ID Not Found to Delete");
    }
    session.close();
    sc.close();
    sf.close();  
  }
}