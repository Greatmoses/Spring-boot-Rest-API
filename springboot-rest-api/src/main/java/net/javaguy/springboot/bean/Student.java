package net.javaguy.springboot.bean;

public class Student {
    private int id;
    private String firstName;
    private String lastName;

    // Constructor
    public Student(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getters (needed for JSON conversion)
    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}
