package bcu.de26.librarysystem.commands;

import java.time.LocalDate;
import java.util.List;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Book;
import bcu.de26.librarysystem.model.Library;
import bcu.de26.librarysystem.model.Patron;

public class ShowPatron implements Command {
    
    private final int patronId;

    public ShowPatron(int patronId) {
        this.patronId = patronId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(patronId);
        List<Book> borrowedBooks = patron.getBooks();
        System.out.println("Patron ID: " + patron.getId());
        System.out.println("Name: " + patron.getName());
        System.out.println("Phone: " + patron.getPhone());
        System.out.println("Email: " + patron.getEmail());
        System.out.println("Books borrowed: " + borrowedBooks.size());
        for (Book book : borrowedBooks) {
            String details = book.getDetailsShort();
            LocalDate dueDate = book.getDueDate();
            if (dueDate != null) {
                details += " (due " + dueDate + ")";
            }
            System.out.println(details);
        }
    }
}
