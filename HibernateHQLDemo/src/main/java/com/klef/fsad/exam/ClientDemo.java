package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD 1

        Invoice i1 = new Invoice();

        i1.setId(103);
        i1.setName("Afreen");
        i1.setDate("01-05-2026");
        i1.setStatus("Paid");

        session.save(i1);

        // INSERT RECORD 2

        Invoice i2 = new Invoice();

        i2.setId(104);
        i2.setName("Nazia");
        i2.setDate("02-05-2026");
        i2.setStatus("Pending");

        session.save(i2);

        tx.commit();

        System.out.println("Records Inserted");

        // HQL QUERY

        Query q = session.createQuery("from Invoice");

        List<Invoice> list = q.list();

        for(Invoice x : list)
        {
            System.out.println(x.getId());
            System.out.println(x.getName());
            System.out.println(x.getDate());
            System.out.println(x.getStatus());
            System.out.println("----------------");
        }

        session.close();
        sf.close();
    }
}