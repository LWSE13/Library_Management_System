package bcu.de26.librarysystem.commands;

import java.time.LocalDate;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Book;
import bcu.de26.librarysystem.model.Library;
import bcu.de26.librarysystem.model.Patron;

public class RenewBook implements Command {
    private final int patronId;
    private final int bookId;

    public RenewBook(int patronId, int bookId) {
        this.patronId = patronId;
        this.bookId = bookId;

    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(patronId);
        Book book = library.getBookByID(bookId);
        if (!book.isOnLoan()) {
            throw new LibraryException("This book is not on loan and can't be renewed.");
        }
        LocalDate dueDate = book.getDueDate().plusDays(library.getLoanPeriod());
        patron.renewBook(book, dueDate);
        System.out.println(patron.getName() + " Renewed " + book.getTitle() + ". New Due Date " + dueDate);
    }

    @Override
    public boolean changesState() {
        return true;
    }
}
