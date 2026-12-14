package bcu.de26.librarysystem.data;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Loan;
import bcu.de26.librarysystem.model.Patron;
import bcu.de26.librarysystem.model.Book;
import bcu.de26.librarysystem.model.Library;

public class LoanDataManager implements DataManager {
    
    private static final String RESOURCE = LibraryData.dataFiles.get(2).toString();

    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        try (Scanner sc = new Scanner(new File(RESOURCE))) {
            int line_idx = 1;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] properties = line.split(SEPARATOR, -1);
                try {
                    int patronId = Integer.parseInt(properties[0]);
                    int bookId = Integer.parseInt(properties[1]);
                    String startDateRaw = properties[2];
                    String dueDateRaw = properties[3];

                    Patron patron = library.getPatronByID(patronId);
                    Book book = library.getBookByID(bookId);

                    LocalDate startDate = LocalDate.parse(startDateRaw);
                    LocalDate dueDate = LocalDate.parse(dueDateRaw);

                    Loan loan = new Loan(patron, book, startDate, dueDate);
                    book.setLoan(loan);
                    patron.addBook(book);
                    library.addLoan(loan);
                } catch (NumberFormatException | DateTimeParseException ex) {
                    throw new LibraryException("Unable to parse loan on line " + line_idx
                        + "\nError: " + ex);
                }
                line_idx++;
            }
        }
    }
    
    @Override
    public void storeData(Library library) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
            for (Loan loan: library.getLoans()) {
                out.print(loan.getPatron().getId() + SEPARATOR);
                out.print(loan.getBook().getId() + SEPARATOR);
                out.print(loan.getStartDate() + SEPARATOR);
                out.print(loan.getDueDate() + SEPARATOR);
                out.println();
            }
        }
    }
}