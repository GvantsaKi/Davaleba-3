package org.example;

import net.datafaker.Faker;

public class BankAccount {
    double balance;
    Faker faker = new Faker();

    public void generateBalance() {
        balance = faker.number().randomDouble(2, 0, 1000);
    }

    public void checkBalance() {
        if (balance < 100) {
            System.out.println("ბალანსი დაბალია");
        } else {
            System.out.println(balance);
        }
    }
}
