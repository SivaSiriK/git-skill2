package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT
        Product p1 = new Product("Laptop", "Dell i5", 55000, 10);
        dao.saveProduct(p1);

        Product p2 = new Product("Mobile", "Samsung", 20000, 15);
        dao.saveProduct(p2);

        // FETCH
        Product p = dao.getProduct(1);
        if (p != null) {
            System.out.println("Fetched: " + p);
        } else {
            System.out.println("Product not found");
        }

        // UPDATE
        dao.updateProduct(1, 60000, 8);

        // DELETE
        dao.deleteProduct(2);
    }
}