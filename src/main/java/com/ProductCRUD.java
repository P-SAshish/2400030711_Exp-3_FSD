package com;

import com.kluniversity.HibernateUtil;
import com.kluniversity.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductCRUD {

    // CREATE
    public static void addProduct(Product p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(p);
        tx.commit();
        session.close();
        System.out.println("✅ Product added: " + p);
    }

    // READ
    public static Product getProduct(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Product p = session.get(Product.class, id);
        session.close();
        System.out.println("✅ Product retrieved: " + p);
        return p;
    }

    // UPDATE
    public static void updateProduct(Integer id, double newPrice, int newQty) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Product p = session.get(Product.class, id);
        if (p != null) {
            p.setPrice(newPrice);
            p.setQuantity(newQty);
            session.merge(p);
            System.out.println("✅ Product updated: " + p);
        }
        tx.commit();
        session.close();
    }

    // DELETE
    public static void deleteProduct(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Product p = session.get(Product.class, id);
        if (p != null) {
            session.remove(p);
            System.out.println("✅ Product deleted: " + p);
        }
        tx.commit();
        session.close();
    }
}