package com.kanhaiya;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class main {

public static void main(String[] args) {

Session session = hibernateutil.getSessionFactory().openSession();

Transaction tx = session.beginTransaction();

hotel h = new hotel(1,"Taj Hotel","Available","Mumbai",5000);

session.save(h);

tx.commit();

session.close();

System.out.println("Hotel data inserted successfully");

}

}