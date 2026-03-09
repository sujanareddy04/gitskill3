package com.inventory.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDAO {

    // INSERT
    public void saveProduct(Product product) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(product);
            tx.commit();
            System.out.println("Product inserted successfully!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // HQL: Fetch All Products
    public void getAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Product> query = session.createQuery("from Product", Product.class);
            List<Product> products = query.list();

            for (Product p : products) {
                System.out.println(p);
            }
        }
    }

    // HQL: Fetch Products by Category
    public void getProductsByCategory(String category) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Product> query = session.createQuery(
                    "from Product where category = :cat", Product.class);

            query.setParameter("cat", category);

            List<Product> products = query.list();

            for (Product p : products) {
                System.out.println(p);
            }
        }
    }

    // HQL: Update price using HQL
    public void updatePriceByCategory(String category, double newPrice) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Query query = session.createQuery(
                    "update Product set price = :price where category = :cat");

            query.setParameter("price", newPrice);
            query.setParameter("cat", category);

            int rows = query.executeUpdate();
            System.out.println(rows + " record(s) updated");

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}