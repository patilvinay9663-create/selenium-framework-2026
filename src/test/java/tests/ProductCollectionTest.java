package tests;

import java.util.ArrayList;

public class ProductCollectionTest {

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        Product product1 = new Product("Sauce Labs Backpack", 29.99);
        Product product2 = new Product("Sauce Labs Bike Light", 9.99);

        products.add(product1);
        products.add(product2);
        
        products.get(0).price=33.5;
        
        Product product3 = new Product("Sauce Labs Fleece Jacket", 49.99);
        
        products.set(0, product3);
        products.remove(0);

        System.out.println("Total Products: " + products.size());

        System.out.println("First Product Details:");

        Product p = products.get(0);

        System.out.println("Product Name: " + p.name);
        System.out.println("Product Price: " + p.price);

        System.out.println("Second Product Details:");

        System.out.println("Product Name: " + products.get(1).name);
        System.out.println("Product Price: " + products.get(1).price);

        System.out.println("All Product Details:");

        for (Product product : products) {

            System.out.println("Product Name: " + product.name);
            System.out.println("Product Price: " + product.price);

        }
    }
}