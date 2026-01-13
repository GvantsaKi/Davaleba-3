package org.example;

import net.datafaker.Faker;

public class App {
    public static void main(String[] args) {
        //პირველი
        Car car = new Car();
        car.generateData();
        car.printInfo();

        //მეორე მერვე
        Faker faker = new Faker();
        User user = new User(faker.name().firstName());
        user.address.generateAddress();

        System.out.println(user.name);
        System.out.println(user.address.city);
        System.out.println(user.address.country);

        User secondUser = new User(faker.name().firstName(), faker.internet().emailAddress());
        secondUser.address.generateAddress();

        System.out.println(secondUser.name);
        System.out.println(secondUser.email);
        System.out.println(secondUser.address.city);
        System.out.println(secondUser.address.country);


        //მესამე
        Student student = new Student();
        student.generateData();

        System.out.println(student.getName());
        System.out.println(student.getAge());
        System.out.println(student.getGrade());

        //მეცხრე
        Student firstStudent = new Student();
        Student secondStudent = new Student();

        firstStudent.generateData();
        secondStudent.generateData();

        System.out.println("First Student ID: " + firstStudent.getStudentId());
        System.out.println("Second Student ID: " + secondStudent.getStudentId());

        System.out.println(firstStudent.equals(secondStudent));


        //მეოთხე
        Calculator calculator = new Calculator();

        int number1 = calculator.generateRandomNumber();
        int number2 = calculator.generateRandomNumber();
        int number3 = calculator.generateRandomNumber();

        calculator.multiply(number1, number2);
        calculator.multiply(number1, number2, number3);


        //მეხუთე
        Book book = new Book();
        book.generateBookData();

        System.out.println(book);

        //მეექვსე
        BankAccount account = new BankAccount();

        account.generateBalance();
        account.checkBalance();

        //მეშვიდე
        Product product = new Product();
        product.generateData();

        System.out.println("Original price: " + product.price);
        System.out.println("Discount: " + product.discount);
        System.out.println("Price after discount: " + product.discountedPrice());


    }
}
