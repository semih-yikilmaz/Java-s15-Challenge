package com.workintech.library.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private final int id;
    private final Book book;
    private final Reader reader;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(LocalDate borrowDate, Reader reader, Book book, int id) {
        this.dueDate = borrowDate.plusDays(reader.getLoanPeriod());
        this.borrowDate = borrowDate;
        this.reader = reader;
        this.book = book;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public Reader getReader() {
        return reader;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public boolean markAsReturned(LocalDate returnDate) {
        if (returnDate == null || isReturned() || returnDate.isBefore(borrowDate)) {
            return false;
        }

        this.returnDate = returnDate;
        return true;
    }

    public long getLateDays() {
        if (!isReturned() || !returnDate.isAfter(dueDate)) {
            return 0;
        }

        return ChronoUnit.DAYS.between(dueDate, returnDate);
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", book=" + book +
                ", reader=" + reader +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                '}';
    }
}
