package bcu.de26.librarysystem.model;

import java.util.*;

import bcu.de26.librarysystem.main.LibraryException;

public class Library {
    
    private final int loanPeriod = 7;
    private final Map<Integer, Patron> patrons = new TreeMap<>();
    private final Map<Integer, Book> books = new TreeMap<>();
    private final Map<Integer, Loan> loans = new TreeMap<>();

    public int getLoanPeriod() {
        return loanPeriod;
    }

    public List<Book> getBooks() {
        List<Book> out = new ArrayList<>(books.values());
        return Collections.unmodifiableList(out);
    }

    public List<Patron> getPatrons() {
        List<Patron> out = new ArrayList<>(patrons.values());
        return Collections.unmodifiableList(out);
    }

    public List<Loan> getLoans() {
        List<Loan> out = new ArrayList<>(loans.values());
        return Collections.unmodifiableList(out);
    }

    public Book getBookByID(int id) throws LibraryException {
        if (!books.containsKey(id)) {
            throw new LibraryException("There is no book with that ID.");
        }
        return books.get(id);
    }

    public Patron getPatronByID(int id) throws LibraryException {
        if (!patrons.containsKey(id)) {
            throw new LibraryException("There is no patron with that ID.");
        }
        return patrons.get(id);
    }

    public Loan getLoanByBookID(int id) throws LibraryException {
        if (!loans.containsKey(id)) {
            throw new LibraryException("There is no loan associated with that book ID.");
        }
        return loans.get(id);
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Duplicate book ID.");
        }
        books.put(book.getId(), book);
    }

    public void addPatron(Patron patron) {
        if (patrons.containsKey(patron.getId())) {
            throw new IllegalArgumentException("Duplicate patron ID.");
        }
        patrons.put(patron.getId(), patron);
    }

    public void addLoan(Loan loan) {
        if (loans.containsKey(loan.getBook().getId())) {
            throw new IllegalArgumentException("Duplicate loan ID.");
        }
        loans.put(loan.getBook().getId(), loan);
    }

    public void removeLoan(Loan loan) {
        // TODO (8.1 loan history): this removes the loan entirely, so no history is kept.
        // If we do 8.1, keep the loan and mark it as returned instead.    
        loans.remove(loan.getBook().getId());
    }

    public void replaceWith(Library other) {
        patrons.clear();
        books.clear();
        loans.clear();
        patrons.putAll(other.patrons);
        books.putAll(other.books);
        loans.putAll(other.loans);
    }
}
