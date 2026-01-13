package org.example;
import net.datafaker.Faker;

public class Student {
    private String name;
    private int age;
    private int grade;
    private String studentId;
    Faker faker = new Faker();

    public void generateData() {
        this.name = faker.name().firstName();
        this.age = faker.number().numberBetween(18, 30);
        this.grade = faker.number().numberBetween(51, 100);
        this.studentId = faker.idNumber().valid();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public boolean equals(Object obj) {
        Student other = (Student) obj;
        return this.studentId.equals(other.studentId);
    }
}
