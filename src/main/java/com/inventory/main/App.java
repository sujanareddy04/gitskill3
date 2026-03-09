package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT
        dao.saveProduct(new Product("Laptop", "Electronics", 75000, 5));
        dao.saveProduct(new Product("Mouse", "Electronics", 1500, 20));
        dao.saveProduct(new Product("Chair", "Furniture", 3500, 10));

        // FETCH ALL
        System.out.println("---- All Products ----");
        dao.getAllProducts();

        // FETCH BY CATEGORY
        System.out.println("---- Electronics ----");
        dao.getProductsByCategory("Electronics");

        // UPDATE USING HQL
        dao.updatePriceByCategory("Electronics", 80000);

        // FETCH AGAIN
        System.out.println("---- After Update ----");
        dao.getAllProducts();
    }
}
