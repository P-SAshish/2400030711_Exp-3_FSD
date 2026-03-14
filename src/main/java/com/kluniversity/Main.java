package com.kluniversity;

public class Main {
    public static void main(String[] args) {

        // Add extra products for HQL demo
        ProductCRUD.addProduct(new Product("Keyboard", "Electronics", 1500, 30));
        ProductCRUD.addProduct(new Product("Monitor", "Electronics", 12000, 15));
        ProductCRUD.addProduct(new Product("Chair", "Furniture", 5000, 8));
        ProductCRUD.addProduct(new Product("Pencil", "Stationery", 5, 1000));

        // Sorting
        HQLOperations.sortByPriceAsc();
        HQLOperations.sortByPriceDesc();
        HQLOperations.sortByQuantityDesc();

        // Pagination
        HQLOperations.paginationFirst3();
        HQLOperations.paginationNext3();

        // Aggregates
        HQLOperations.countTotal();
        HQLOperations.countInStock();
        HQLOperations.minMaxPrice();
        HQLOperations.groupByDescription();

        // Filter & LIKE
        HQLOperations.filterByPriceRange(100, 10000);
        HQLOperations.likeStartsWith("M");
        HQLOperations.likeEndsWith("k");
        HQLOperations.likeContains("e");
    }
}