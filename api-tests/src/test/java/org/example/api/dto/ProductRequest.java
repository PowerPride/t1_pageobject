package org.example.api.dto;

public class ProductRequest {

    private final String name;
    private final Double price;

    public ProductRequest(String name, Double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }
}