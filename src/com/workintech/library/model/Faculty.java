package com.workintech.library.model;

import com.workintech.library.enums.AcademicTitle;

import java.time.LocalDate;

public class Faculty extends Reader{
    private String facultyNumber;
    private String department;
    private AcademicTitle academicTitle;
    private static final int MAX_BOOK_LIMIT = 10;
    private static final int LOAN_PERIOD = 30;

    public Faculty(int id, String firstName, String lastName, LocalDate registrationDate, String facultyNumber, String department, AcademicTitle academicTitle) {
        super(id, firstName, lastName, registrationDate);
        this.facultyNumber = facultyNumber;
        this.department = department;
        this.academicTitle = academicTitle;
    }

    public String getFacultyNumber() {
        return facultyNumber;
    }

    public void setFacultyNumber(String facultyNumber) {
        this.facultyNumber = facultyNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public AcademicTitle getAcademicTitle() {
        return academicTitle;
    }

    public void setAcademicTitle(AcademicTitle academicTitle) {
        this.academicTitle = academicTitle;
    }

    @Override
    public int getMaxBookLimit() {
        return MAX_BOOK_LIMIT;
    }

    @Override
    public int getLoanPeriod() {
        return LOAN_PERIOD;
    }

    @Override
    public String whoAreYou() {
        return "I am a faculty member who is registered under number " + facultyNumber;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", facultyNumber=" + facultyNumber +
                ", department=" + department +
                ", academicTitle=" + academicTitle;
    }
}
