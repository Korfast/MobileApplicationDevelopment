package com.example.lab2.domain;

public class Electronics extends Product {
    private int warrantyMonths;

    public Electronics(String name, double price, int quantity, int warrantyMonths) {
        super(name, price, quantity);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String toString() {
        return "Electronics{" +
                super.toString() +
                ", warrantyMonths=" + warrantyMonths +
                '}';
    }
}