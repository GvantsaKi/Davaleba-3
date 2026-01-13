package org.example;

import net.datafaker.Faker;

public class Car {
    String brand;
    String model;
    int year;
    Faker faker = new Faker();

    public void generateData() {
        brand = faker.vehicle().manufacturer();
        model = faker.vehicle().model();
        year = faker.number().numberBetween(2000, 2025);

    }

    public void printInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}
