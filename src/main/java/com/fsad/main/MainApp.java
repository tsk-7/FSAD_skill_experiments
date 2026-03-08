package com.fsad.main;

import com.fsad.dao.ProductDAO;
import com.fsad.entity.Product;

public class MainApp {

public static void main(String[] args) {

ProductDAO dao = new ProductDAO();

// Insert multiple products
Product p1 = new Product("Laptop","Dell i5",50000,10);
Product p2 = new Product("Mobile","Samsung",20000,20);
Product p3 = new Product("Headphones","Sony",3000,15);

dao.insertProduct(p1);
dao.insertProduct(p2);
dao.insertProduct(p3);

// Retrieve product
Product result = dao.getProduct(1);
System.out.println("Product Name: " + result.getName());

// Update price
dao.updateProduct(1,55000);

// Delete discontinued product
dao.deleteProduct(3);

}
}