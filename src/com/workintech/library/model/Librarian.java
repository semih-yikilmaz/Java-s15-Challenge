package com.workintech.library.model;

public class Librarian extends Person{
    private final String employeeNumber;
    private String password;

    public Librarian(int id, String firstName, String lastName, String employeeNumber, String password) {
        super(id, firstName, lastName);
        this.employeeNumber = employeeNumber;
        this.password = password;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String whoAreYou() {
        return "I am a librarian who is registered under number " + employeeNumber;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", employeeNumber=" + employeeNumber;
    }
}
