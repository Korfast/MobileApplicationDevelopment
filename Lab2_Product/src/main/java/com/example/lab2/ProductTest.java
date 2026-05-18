package com.example.lab2;

import com.example.lab2.domain.*;

public class ProductTest {
    public static void main(String[] args) {
        Product generic = new Product("Generic", 9.99, 50);
        Electronics laptop = new Electronics("Gaming Laptop", 1500.0, 5, 12);
        Clothing tShirt = new Clothing("Cotton T-Shirt", 19.99, 100, "L");
        Food apple = new Food("Organic Apple", 0.99, 200, "2024-12-31");
        Book novel = new Book("The Great Novel", 14.99, 30, "Jane Doe");

        System.out.println("--- Product Inventory ---");
        System.out.println(generic);
        System.out.println(laptop);
        System.out.println(tShirt);
        System.out.println(apple);
        System.out.println(novel);
    }
}


