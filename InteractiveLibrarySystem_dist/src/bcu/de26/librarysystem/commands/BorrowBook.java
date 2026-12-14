package bcu.de26.librarysystem.commands;

import java.time.LocalDate;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Book;
import bcu.de26.librarysystem.model.Library;
import bcu.de26.librarysystem.model.Patron;

public class BorrowBook implements Command {
    
    private final int patronId;
    private final int bookId;

    public BorrowBook(int patronId, int bookId) {
        this.patronId = patronId;
        this.bookId = bookId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(patronId);
        Book book = library.getBookByID(bookId);
        LocalDate dueDate = currentDate.plusDays(library.getLoanPeriod());
        patron.borrowBook(book, dueDate);
        library.addLoan(book.getLoan());
        System.out.println(patron.getName() + " Borrowed " + book.getTitle() + " due " + dueDate);
    }

    @Override
    public boolean changesState() {
        return true;
    }
}
