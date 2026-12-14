package bcu.de26.librarysystem.commands;

import java.time.LocalDate;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Book;
import bcu.de26.librarysystem.model.Library;

public class ShowBook implements Command {
    
    private final int bookId;

    public ShowBook(int bookId) {
        this.bookId = bookId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Book book = library.getBookByID(bookId);
        System.out.println(book.getDetailsLong());
    }
}