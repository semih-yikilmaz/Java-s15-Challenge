package com.workintech.library;

import com.workintech.library.model.*;
import com.workintech.library.service.*;
import com.workintech.library.enums.AcademicTitle;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library("Central Library");

        BookService bookService = new BookService(library);
        LoanService loanService = new LoanService(library);
        InvoiceService invoiceService = new InvoiceService(library);

        // Authors
        Author author1 = new Author(1, "George", "Orwell", "British");
        Author author2 = new Author(2, "Jack", "London", "American");

        library.addAuthor(author1);
        library.addAuthor(author2);

        // Categories
        Category fiction = new Category("Fiction");
        Category adventure = new Category("Adventure");

        library.addCategory(fiction);
        library.addCategory(adventure);

        // Books
        Book book1 = new Book(
                1, "1984", author1, 1,
                LocalDate.now(), fiction
        );

        Book book2 = new Book(
                2, "Animal Farm", author1, 1,
                LocalDate.now(), fiction
        );

        Book book3 = new Book(
                3, "White Fang", author2, 1,
                LocalDate.now(), adventure
        );

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Readers
        Student student = new Student(
                1, "John", "Smith",
                LocalDate.now(), "S1001", "Computer Science"
        );

        Faculty faculty = new Faculty(
                2, "James", "Brown",
                LocalDate.now(), "F1001",
                "Computer Science", AcademicTitle.PROFESSOR
        );

        library.addReader(student);
        library.addReader(faculty);

        // Librarian
        Librarian librarian = new Librarian(
                3, "Emma", "Wilson", "L1001", "1234"
        );

        library.addLibrarian(librarian);

        //**********
        // gecikme cezası örneği
        Loan lateLoan = new Loan(
                LocalDate.now().minusDays(20),
                student, book1, 99
        );

        student.addBorrowedBook(book1);
        book1.markAsBorrowed();
        library.addLoan(lateLoan);
        //**********

        Scanner scanner = new Scanner(System.in);

        int loanId = 1;
        int invoiceId = 1;

        boolean running = true;

        while (running) {

            System.out.println("\n======= LIBRARY SYSTEM =======");
            System.out.println("1. Add Book");
            System.out.println("2. Find Book by ID");
            System.out.println("3. Search Book by Title");
            System.out.println("4. List Books by Author");
            System.out.println("5. List Books by Category");
            System.out.println("6. Update Book");
            System.out.println("7. Remove Book");
            System.out.println("8. Borrow Book");
            System.out.println("9. Return Book");
            System.out.println("10. Pay Fine");
            System.out.println("11. List All Books");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Book title: ");
                    String title = scanner.nextLine();

                    System.out.println("Available authors:");
                    library.getAuthors().values()
                            .forEach(System.out::println);

                    System.out.print("Author ID: ");
                    int authorId = scanner.nextInt();
                    scanner.nextLine();

                    Author author = library.getAuthors().get(authorId);

                    if (author == null) {
                        System.out.println("Author not found.");
                        break;
                    }

                    System.out.print("Edition: ");
                    int edition = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Available categories:");
                    library.getCategories()
                            .forEach(System.out::println);

                    System.out.print("Category name: ");
                    String categoryName = scanner.nextLine();

                    if (categoryName.isBlank()) {
                        System.out.println("Invalid category.");
                        break;
                    }

                    Category category = new Category(categoryName);

                    if (!library.getCategories().contains(category)) {
                        System.out.println("Category not found.");
                        break;
                    }

                    Book book = new Book(
                            id, title, author, edition,
                            LocalDate.now(), category
                    );

                    if (library.addBook(book)) {
                        System.out.println("Book added successfully.");
                    } else {
                        System.out.println("Book could not be added.");
                    }
                }

                case 2 -> {
                    System.out.print("Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Book book = library.getBooks().get(id);

                    if (book == null) {
                        System.out.println("Book not found.");
                    } else {
                        System.out.println(book);
                    }
                }

                case 3 -> {
                    System.out.print("Book title: ");
                    String title = scanner.nextLine();

                    var result = bookService.searchBook(title);

                    if (result.isEmpty()) {
                        System.out.println("No books found.");
                    } else {
                        result.forEach(System.out::println);
                    }
                }

                case 4 -> {
                    library.getAuthors().values()
                            .forEach(System.out::println);

                    System.out.print("Author ID: ");
                    int authorId = scanner.nextInt();
                    scanner.nextLine();

                    var result = bookService.findBooksByAuthor(authorId);

                    if (result.isEmpty()) {
                        System.out.println("No books found.");
                    } else {
                        result.forEach(System.out::println);
                    }
                }

                case 5 -> {
                    library.getCategories()
                            .forEach(System.out::println);

                    System.out.print("Category name: ");
                    String categoryName = scanner.nextLine();

                    if (categoryName.isBlank()) {
                        System.out.println("Invalid category.");
                        break;
                    }

                    Category category = new Category(categoryName);

                    var result = bookService.findBooksByCategory(category);

                    if (result.isEmpty()) {
                        System.out.println("No books found.");
                    } else {
                        result.forEach(System.out::println);
                    }
                }

                case 6 -> {
                    System.out.print("Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Book book = library.getBooks().get(id);

                    if (book == null) {
                        System.out.println("Book not found.");
                        break;
                    }

                    System.out.print("New title: ");
                    String title = scanner.nextLine();

                    System.out.print("New edition: ");
                    int edition = scanner.nextInt();
                    scanner.nextLine();

                    library.getAuthors().values()
                            .forEach(System.out::println);

                    System.out.print("New author ID: ");
                    int authorId = scanner.nextInt();
                    scanner.nextLine();

                    Author author = library.getAuthors().get(authorId);

                    if (author == null) {
                        System.out.println("Author not found.");
                        break;
                    }

                    library.getCategories()
                            .forEach(System.out::println);

                    System.out.print("New category: ");
                    String categoryName = scanner.nextLine();

                    if (categoryName.isBlank()) {
                        System.out.println("Invalid category.");
                        break;
                    }

                    Category category = new Category(categoryName);

                    if (!library.getCategories().contains(category)) {
                        System.out.println("Category not found.");
                        break;
                    }

                    book.setTitle(title);
                    book.setEdition(edition);
                    book.setAuthor(author);
                    book.setCategory(category);

                    System.out.println("Book updated successfully.");
                }

                case 7 -> {
                    System.out.print("Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Book book = library.getBooks().get(id);

                    if (library.removeBook(book)) {
                        System.out.println("Book removed successfully.");
                    } else {
                        System.out.println("Book could not be removed.");
                    }
                }

                case 8 -> {
                    System.out.println("Registered readers:");
                    library.getReaders().values()
                            .forEach(System.out::println);

                    System.out.print("Reader ID: ");
                    int readerId = scanner.nextInt();

                    System.out.print("Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();

                    if (loanService.borrowBook(loanId, bookId, readerId)) {
                        System.out.println("Book borrowed successfully.");
                        System.out.println("Loan ID: " + loanId);
                        loanId++;
                    } else {
                        System.out.println("Book could not be borrowed.");
                    }
                }

                case 9 -> {
                    System.out.print("Loan ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    if (loanService.returnBook(id)) {
                        System.out.println("Book returned successfully.");

                        if (invoiceService.createInvoice(invoiceId, id)) {
                            Invoice invoice = library.getInvoices()
                                    .get(invoiceId);

                            System.out.println("Late return fine created.");
                            System.out.println("Invoice ID: " + invoiceId);
                            System.out.println("Fine: " + invoice.getAmount());

                            invoiceId++;
                        }
                    } else {
                        System.out.println("Book could not be returned.");
                    }
                }

                case 10 -> {
                    System.out.println("Invoices:");
                    library.getInvoices().values()
                            .forEach(System.out::println);

                    System.out.print("Invoice ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    if (invoiceService.payInvoice(id)) {
                        System.out.println("Fine paid successfully.");
                    } else {
                        System.out.println("Payment failed.");
                    }
                }

                case 11 -> {
                    library.getBooks().values()
                            .forEach(System.out::println);
                }

                case 0 -> {
                    running = false;
                    System.out.println("Library system closed.");
                }

                default -> System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}