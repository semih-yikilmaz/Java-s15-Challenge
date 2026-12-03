package com.workintech.library.service;

import com.workintech.library.model.Book;
import com.workintech.library.model.Category;
import com.workintech.library.model.Library;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BookService {
    private final Library library;

    public BookService(Library library) {
        this.library = library;
    }

    public List<Book> searchBook(String title) {
        List<Book> result = new ArrayList<>();

        if (title == null || title.isBlank()) {
            return result;
        }

        for (Book book : library.getBooks().values()) {
            if (book.getTitle().toLowerCase(Locale.ROOT)
                    .contains(title.toLowerCase(Locale.ROOT))) {
                result.add(book);
            }
        }

        return result;
    }

    public List<Book> findBooksByAuthor(int authorId) {
        List<Book> result = new ArrayList<>();

        for (Book book : library.getBooks().values()) {
            if (book.getAuthor().getId() == authorId) {
                result.add(book);
            }
        }

        return result;
    }

    public List<Book> findBooksByCategory(Category category) {
        List<Book> result = new ArrayList<>();

        if (category == null) {
            return result;
        }

        for (Book book : library.getBooks().values()) {
            if (category.equals(book.getCategory())) {
                result.add(book);
            }
        }

        return result;
    }
}
