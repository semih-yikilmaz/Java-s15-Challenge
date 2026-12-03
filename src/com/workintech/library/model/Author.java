package com.workintech.library.model;

public class Author extends Person{
    private final String nationality;

    public Author(int id, String firstName, String lastName, String nationality) {
        super(id, firstName, lastName);
        this.nationality = nationality;
    }

    public String getNationality() {
        return nationality;
    }

    @Override
    public String whoAreYou() {
        return "My name is "+ getFirstName()+ " " + getLastName() +" and I am an author.";
    }

    @Override
    public String toString() {
        return super.toString() + ", nationality=" + nationality;
    }
}
