package org.example;

import net.datafaker.Faker;

public class Address {
    String city;
    String country;

    Faker faker = new Faker();

    public void generateAddress() {
        city = faker.address().city();
        country = faker.address().country();
    }
}
