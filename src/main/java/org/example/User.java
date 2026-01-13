package org.example;

import net.datafaker.Faker;

public class User {
    String name;
    String email;
    Address address;


    public User(String name) {
        this.name = name;
        this.address = new Address();
    }


    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.address = new Address();
    }

}
