package com.example.EmployeeDemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
public class EmployeeDAO {

    private SessionFactory sessionFactory;

    public EmployeeDAO() {
        sessionFactory = Utility.getSessionFactory();
    }

    private Session getSession() {
        return sessionFactory.openSession();
    }

    // INSERT
    public void save(Employee p) {

        Session session = getSession();

        Transaction tx = session.beginTransaction();

        session.persist(p);

        tx.commit();

        session.close();
    }

    // FIND ALL
    public List<Employee> findAll() {

        Session session = getSession();

        List<Employee>products =
                session.createQuery("from Employee", Employee.class)
                       .list();

        session.close();

        return products;
    }

    // FIND BY ID
    public Employee findById(int id) {

        Session session = getSession();

        Employee product =
                session.get(Employee.class, id);

        session.close();

        return product;
    }

    // UPDATE
    public void update(Employee p) {

        Session session = getSession();

        Transaction tx = session.beginTransaction();

        session.merge(p);

        tx.commit();

        session.close();
    }

    // DELETE
    public void delete(int id) {

        Session session = getSession();

        Transaction tx = session.beginTransaction();

        Employee product =
                session.get(Employee.class, id);

        if (product != null) {
            session.remove(product);
        }

        tx.commit();

        session.close();
    }
}