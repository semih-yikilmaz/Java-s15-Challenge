package com.workintech.library.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Reader extends Person{
    private final List<Book> borrowedBooks = new ArrayList<>();
    private final LocalDate registrationDate;

    public Reader(int id, String firstName, String lastName, LocalDate registrationDate) {
        super(id, firstName, lastName);
        this.registrationDate = registrationDate;
    }

    public List<Book> getBorrowedBooks() {
        return List.copyOf(borrowedBooks);
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public abstract int getLoanPeriod();

    public abstract int getMaxBookLimit();

    public boolean canBorrowBook(){
        return borrowedBooks.size() < getMaxBookLimit();
    }

    public boolean addBorrowedBook(Book book){
        if(book == null || !canBorrowBook() || borrowedBooks.contains(book)){
            return false;
        }
        return borrowedBooks.add(book);
    }

    public boolean removeBorrowedBook(Book book){
        return borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", registrationDate=" + registrationDate +
                ", borrowedBookCount=" + borrowedBooks.size();
    }
}
