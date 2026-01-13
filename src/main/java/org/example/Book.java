package org.example;

import net.datafaker.Faker;

public class Book {
    String title;
    String author;
    int pages;
    Faker faker = new Faker();

    public void generateBookData() {
        title = faker.book().title();
        author = faker.book().author();
        pages = faker.number().numberBetween(1, 900);
    }

    @Override
    public String toString() {
        return "Book: " + title + " by " + author + " " + pages + " pages";
    }
}
