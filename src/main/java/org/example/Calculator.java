package org.example;

import net.datafaker.Faker;

public class Calculator {
    Faker faker = new Faker();

    public void multiply(int a, int b) {
        System.out.println(a * b);
    }

    public void multiply(int a, int b, int c) {
        System.out.println(a * b * c);
    }

    public int generateRandomNumber() {
        return faker.number().numberBetween(1, 50);
    }
}
