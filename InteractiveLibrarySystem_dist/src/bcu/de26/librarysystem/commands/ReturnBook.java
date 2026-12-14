package bcu.de26.librarysystem.commands;

import java.time.LocalDate;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Book;
import bcu.de26.librarysystem.model.Library;
import bcu.de26.librarysystem.model.Loan;
import bcu.de26.librarysystem.model.Patron;

public class ReturnBook implements Command {
    private final int patronId;
    private final int bookId;

    public ReturnBook(int patronId, int bookId) {
        this.patronId = patronId;
        this.bookId = bookId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(patronId);
        Book book = library.getBookByID(bookId);
        Loan loan = book.getLoan();
        patron.returnBook(book);
        library.removeLoan(loan);
        System.out.println(book.getDetailsShort() + " successfully returned.");
    }

    @Override
    public boolean changesState() {
        return true;
    }
}
