package org.example;

import net.datafaker.Faker;

public class Product {
    double price;
    double discount;
    Faker faker = new Faker();

    public void generateData() {
        price = faker.number().randomDouble(2, 10, 1000);
        discount = faker.number().randomDouble(2, 30, 80);
    }

    public double discountedPrice() {
        return price - discount;
    }
}
