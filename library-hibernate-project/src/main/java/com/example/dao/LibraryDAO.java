package com.example.dao;

import com.example.entity.Library;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class LibraryDAO {

    public void insert(Library library) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(library);
        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Library lib = session.get(Library.class, id);
        if (lib != null) {
            session.delete(lib);
        }

        tx.commit();
        session.close();
    }
}
