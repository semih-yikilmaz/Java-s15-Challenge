package com.workintech.library.service;

import com.workintech.library.model.Book;
import com.workintech.library.model.Reader;
import com.workintech.library.model.Library;
import com.workintech.library.model.Loan;

import java.time.LocalDate;

public class LoanService {

    private final Library library;

    public LoanService(Library library) {
        this.library = library;
    }

    public boolean borrowBook(int loanId, int bookId, int readerId) {
        Book book = library.getBooks().get(bookId);
        Reader reader = library.getReaders().get(readerId);

        if (book == null || reader == null
                || !book.isAvailable()
                || !reader.canBorrowBook()
                || reader.getBorrowedBooks().contains(book)
                || library.getLoans().containsKey(loanId)) {
            return false;
        }

        Loan loan = new Loan(LocalDate.now(), reader, book, loanId);

        reader.addBorrowedBook(book);
        book.markAsBorrowed();
        library.addLoan(loan);

        return true;
    }

    public boolean returnBook(int loanId) {
        Loan loan = library.getLoans().get(loanId);

        if (loan == null || loan.isReturned()) {
            return false;
        }

        Book book = loan.getBook();
        Reader reader = loan.getReader();

        if (book.isAvailable() || !reader.getBorrowedBooks().contains(book)) {
            return false;
        }

        if (!loan.markAsReturned(LocalDate.now())) {
            return false;
        }

        reader.removeBorrowedBook(book);
        book.markAsAvailable();

        return true;
    }
}