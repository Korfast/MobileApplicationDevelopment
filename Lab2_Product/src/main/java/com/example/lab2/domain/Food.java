package com.example.lab2.domain;

public class Food extends Product {
    private String expirationDate;

    public Food(String name, double price, int quantity, String expirationDate) {
        super(name, price, quantity);
        this.expirationDate = expirationDate;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    @Override
    public String toString() {
        return "Food{" +
                super.toString() +
                ", expirationDate='" + expirationDate + '\'' +
                '}';
    }
}