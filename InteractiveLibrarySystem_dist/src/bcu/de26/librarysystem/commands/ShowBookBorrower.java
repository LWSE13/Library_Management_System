package bcu.de26.librarysystem.commands;
import java.time.LocalDate;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Book;
import bcu.de26.librarysystem.model.Library;
import bcu.de26.librarysystem.model.Loan;

public class ShowBookBorrower implements Command{
    // hold bookId and loan
    private final int bookId;
    private Loan loan;
// constructor for id
    public ShowBookBorrower(int bookId) {
        this.bookId = bookId;

    }
//get bookbyid
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Book book = library.getBookByID(bookId);
        loan = book.getLoan();
        
    }
// return the loan
    public Loan getLoan() {
        return loan;
    }

}
