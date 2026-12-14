package bcu.de26.librarysystem.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

import bcu.de26.librarysystem.main.LibraryException;

public class Patron {
    
    private int id;
    private String name;
    private String phone;
    private String email;
    private final List<Book> books = new ArrayList<>();
    
    public Patron(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = "";
    }

    public Patron(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public void borrowBook(Book book, LocalDate dueDate) throws LibraryException {
        if (book.isOnLoan()) {
            throw new LibraryException("This book is on loan and can't be borrowed.");
        }
        Loan loan = new Loan(this, book, LocalDate.now(), dueDate);
        book.setLoan(loan);
        addBook(book);
    }

    public void renewBook(Book book, LocalDate dueDate) throws LibraryException {
        if (!books.contains(book)) {
            throw new LibraryException("This book is not being borrowed by this patron. So they can't renew it.");
        }
        book.setDueDate(dueDate);
    }

    public void returnBook(Book book) throws LibraryException {
        if (!books.contains(book)) {
            throw new LibraryException("Book is not being borrowed by this patron");
        }
        books.remove(book);
        book.returnToLibrary();
    }
    
    public void addBook(Book book) {
        books.add(book);
    }
}