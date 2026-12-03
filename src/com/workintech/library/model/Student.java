package com.workintech.library.model;

import java.time.LocalDate;

public class Student extends Reader{
    private String studentNumber;
    private String department;
    private static final int MAX_BOOK_LIMIT = 5;
    private static final int LOAN_PERIOD = 15;

    public Student(int id, String firstName, String lastName, LocalDate registrationDate, String studentNumber, String department) {
        super(id, firstName, lastName, registrationDate);
        this.studentNumber = studentNumber;
        this.department = department;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public int getMaxBookLimit() {
        return MAX_BOOK_LIMIT;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public int getLoanPeriod() {
        return LOAN_PERIOD;
    }

    @Override
    public String whoAreYou() {
        return "I am a student who is registered under number " + studentNumber;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", studentNumber=" + studentNumber +
                ", department=" + department;
    }
}
