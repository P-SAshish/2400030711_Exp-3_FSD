package com.kluniversity;

import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class HQLOperations {

    // 1. Sort by price ASCENDING
    public static void sortByPriceAsc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Product> query = session.createQuery(
            "FROM Product ORDER BY price ASC", Product.class);
        List<Product> list = query.list();
        System.out.println("\n--- Sort by Price ASC ---");
        list.forEach(System.out::println);
        session.close();
    }

    // 2. Sort by price DESCENDING
    public static void sortByPriceDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Product> query = session.createQuery(
            "FROM Product ORDER BY price DESC", Product.class);
        List<Product> list = query.list();
        System.out.println("\n--- Sort by Price DESC ---");
        list.forEach(System.out::println);
        session.close();
    }

    // 3. Sort by quantity highest first
    public static void sortByQuantityDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Product> query = session.createQuery(
            "FROM Product ORDER BY quantity DESC", Product.class);
        List<Product> list = query.list();
        System.out.println("\n--- Sort by Quantity DESC ---");
        list.forEach(System.out::println);
        session.close();
    }

    // 4. Pagination - First 3 products
    public static void paginationFirst3() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Product> query = session.createQuery("FROM Product", Product.class);
        query.setFirstResult(0);
        query.setMaxResults(3);
        List<Product> list = query.list();
        System.out.println("\n--- Pagination: First 3 Products ---");
        list.forEach(System.out::println);
        session.close();
    }

    // 5. Pagination - Next 3 products
    public static void paginationNext3() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Product> query = session.createQuery("FROM Product", Product.class);
        query.setFirstResult(3);
        query.setMaxResults(3);
        List<Product> list = query.list();
        System.out.println("\n--- Pagination: Next 3 Products ---");
        list.forEach(System.out::println);
        session.close();
    }

    // 6. Count total products
    public static void countTotal() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Long> query = session.createQuery(
            "SELECT COUNT(p) FROM Product p", Long.class);
        System.out.println("\n--- Total Products: " + query.uniqueResult() + " ---");
        session.close();
    }

    // 7. Count products where quantity > 0
    public static void countInStock() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Long> query = session.createQuery(
            "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class);
        System.out.println("\n--- Products In Stock: " + query.uniqueResult() + " ---");
        session.close();
    }

    // 8. Min and Max price
    public static void minMaxPrice() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Double> minQ = session.createQuery(
            "SELECT MIN(p.price) FROM Product p", Double.class);
        Query<Double> maxQ = session.createQuery(
            "SELECT MAX(p.price) FROM Product p", Double.class);
        System.out.println("\n--- Min Price: " + minQ.uniqueResult() +
                           " | Max Price: " + maxQ.uniqueResult() + " ---");
        session.close();
    }

    // 9. Group by description
    public static void groupByDescription() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Object[]> query = session.createQuery(
            "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
            Object[].class);
        System.out.println("\n--- Group by Description ---");
        query.list().forEach(row ->
            System.out.println("Category: " + row[0] + " | Count: " + row[1]));
        session.close();
    }

    // 10. Filter by price range
    public static void filterByPriceRange(double min, double max) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Product> query = session.createQuery(
            "FROM Product p WHERE p.price BETWEEN :min AND :max", Product.class);
        query.setParameter("min", min);
        query.setParameter("max", max);
        System.out.println("\n--- Products between " + min + " and " + max + " ---");
        query.list().forEach(System.out::println);
        session.close();
    }

    // 11. LIKE - starts with
    public static void likeStartsWith(String prefix) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Product> query = session.createQuery(
            "FROM Product p WHERE p.name LIKE :pattern", Product.class);
        query.setParameter("pattern", prefix + "%");
        System.out.println("\n--- Names starting with '" + prefix + "' ---");
        query.list().forEach(System.out::println);
        session.close();
    }

    // 12. LIKE - ends with
    public static void likeEndsWith(String suffix) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Product> query = session.createQuery(
            "FROM Product p WHERE p.name LIKE :pattern", Product.class);
        query.setParameter("pattern", "%" + suffix);
        System.out.println("\n--- Names ending with '" + suffix + "' ---");
        query.list().forEach(System.out::println);
        session.close();
    }

    // 13. LIKE - contains
    public static void likeContains(String keyword) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Product> query = session.createQuery(
            "FROM Product p WHERE p.name LIKE :pattern", Product.class);
        query.setParameter("pattern", "%" + keyword + "%");
        System.out.println("\n--- Names containing '" + keyword + "' ---");
        query.list().forEach(System.out::println);
        session.close();
    }
}