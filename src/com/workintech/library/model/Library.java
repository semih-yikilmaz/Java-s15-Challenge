package com.workintech.library.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {
    private String name;
    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, Reader> readers = new HashMap<>();
    private final Map<Integer, Author> authors = new HashMap<>();
    private final Map<Integer, Librarian> librarians = new HashMap<>();
    private final Map<Integer, Loan> loans = new HashMap<>();
    private final Map<Integer, Invoice> invoices = new HashMap<>();
    private final Set<Category> categories = new HashSet<>();

    public Library(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<Integer, Book> getBooks() {
        return Map.copyOf(books);
    }

    public Map<Integer, Reader> getReaders() {
        return Map.copyOf(readers);
    }

    public Map<Integer, Author> getAuthors() {
        return Map.copyOf(authors);
    }

    public Map<Integer, Librarian> getLibrarians() {
        return Map.copyOf(librarians);
    }

    public Set<Category> getCategories() {
        return Set.copyOf(categories);
    }

    public boolean addBook(Book book) {
        if (book == null || books.containsKey(book.getId())) {
            return false;
        }

        books.put(book.getId(), book);
        return true;
    }

    public boolean removeBook(Book book) {
        if (book == null || !books.containsKey(book.getId()) || !books.get(book.getId()).isAvailable()) {
            return false;
        }

        books.remove(book.getId());
        return true;
    }

    public boolean addReader(Reader reader){
        if(reader == null || readers.containsKey(reader.getId())){
            return false;
        }
        readers.put(reader.getId(), reader);
        return true;
    }

    public boolean removeReader (Reader reader) {
        if (reader == null || !readers.containsKey(reader.getId()) || !readers.get(reader.getId()).getBorrowedBooks().isEmpty()) {
            return false;
        }

        readers.remove(reader.getId());
        return true;
    }

    public boolean addAuthor(Author author){
        if(author == null || authors.containsKey(author.getId())){
            return false;
        }
        authors.put(author.getId(), author);
        return true;
    }

    public boolean removeAuthor(Author author) {
        if (author == null || !authors.containsKey(author.getId())) {
            return false;
        }

        for (Book book : books.values()) {
            if (book.getAuthor().getId() == author.getId()) {
                return false;
            }
        }

        authors.remove(author.getId());
        return true;
    }

    public boolean addLibrarian(Librarian librarian){
        if(librarian == null || librarians.containsKey(librarian.getId())){
            return false;
        }
        librarians.put(librarian.getId(), librarian);
        return true;
    }

    public boolean removeLibrarian(Librarian librarian) {
        if (librarian == null || !librarians.containsKey(librarian.getId())) {
            return false;
        }

        librarians.remove(librarian.getId());
        return true;
    }

    public Map<Integer, Loan> getLoans() {
        return Map.copyOf(loans);
    }

    public boolean addLoan(Loan loan) {
        if (loan == null || loans.containsKey(loan.getId())) {
            return false;
        }

        loans.put(loan.getId(), loan);
        return true;
    }

    public Map<Integer, Invoice> getInvoices() {
        return Map.copyOf(invoices);
    }

    public boolean addInvoice(Invoice invoice) {
        if (invoice == null || invoices.containsKey(invoice.getId())) {
            return false;
        }

        invoices.put(invoice.getId(), invoice);
        return true;
    }

    public boolean addCategory(Category category){
        if(category == null || categories.contains(category)){
            return false;
        }
        return categories.add(category);
    }

    public boolean removeCategory(Category category){
        if(category == null || !categories.contains(category)){
            return false;
        }

        for (Book book : books.values()) {
            if (category.equals(book.getCategory())) {
                return false;
            }
        } // herhangi bir kitap bu kategoriye aitse kategori silinmeyecek

        categories.remove(category);
        return true;
    }

    @Override
    public String toString() {
        return "Library{" +
                "name='" + name + '\'' +
                ", books=" + books +
                ", readers=" + readers +
                ", authors=" + authors +
                ", librarians=" + librarians +
                ", categories=" + categories +
                ", loans=" + loans +
                ", invoices=" + invoices +
                '}';
    }
}
