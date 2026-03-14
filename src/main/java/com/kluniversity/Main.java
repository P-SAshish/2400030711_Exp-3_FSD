package com.kluniversity;

public class Main {
    public static void main(String[] args) {

        // INSERT multiple products
        ProductCRUD.addProduct(new Product("Laptop", "Electronics", 75000, 10));
        ProductCRUD.addProduct(new Product("Mouse", "Electronics", 500, 50));
        ProductCRUD.addProduct(new Product("Desk", "Furniture", 8000, 5));
        ProductCRUD.addProduct(new Product("Notebook", "Stationery", 50, 200));
        ProductCRUD.addProduct(new Product("Pen", "Stationery", 10, 500));

        // READ
        ProductCRUD.getProduct(1);

        // UPDATE
        ProductCRUD.updateProduct(1, 70000, 8);

        // DELETE
        ProductCRUD.deleteProduct(4);
    }
}