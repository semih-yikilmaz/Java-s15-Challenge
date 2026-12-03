package com.workintech.library.model;

import com.workintech.library.enums.BookStatus;

import java.time.LocalDate;

public class Book {
    private final int id;
    private String title;
    private Author author;
    private BookStatus bookStatus = BookStatus.AVAILABLE;
    private int edition;
    private final LocalDate acquisitionDate;
    private Category category;

    public Book(int id, String title, Author author, int edition, LocalDate acquisitionDate, Category category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.edition = edition;
        this.acquisitionDate = acquisitionDate;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public BookStatus getBookStatus() {
        return bookStatus;
    }

    public int getEdition() {
        return edition;
    }

    public void setEdition(int edition) {
        this.edition = edition;
    }

    public LocalDate getAcquisitionDate() {
        return acquisitionDate;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public boolean isAvailable(){
        return bookStatus == BookStatus.AVAILABLE;
    }

    public boolean markAsBorrowed(){
        if (!isAvailable()) {
            return false;
        }
        bookStatus = BookStatus.BORROWED;
        return true;
    }

    public boolean markAsAvailable(){
        if (isAvailable()) {
            return false;
        }
        bookStatus = BookStatus.AVAILABLE;
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Book book)) return false;
        return id == book.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author=" + author +
                ", bookStatus=" + bookStatus +
                ", edition=" + edition +
                ", acquisitionDate=" + acquisitionDate +
                ", category=" + category +
                '}';
    }
}
