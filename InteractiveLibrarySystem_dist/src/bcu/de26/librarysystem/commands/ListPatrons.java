package bcu.de26.librarysystem.commands;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Library;
import bcu.de26.librarysystem.model.Patron;

public class ListPatrons implements Command {
    // Controls whether the command prints the list in the terminal
    private final boolean printToTerminal;
    // Store the list in a variable so that the gui can read later
    private List<Patron> patrons = Collections.emptyList();
    // The terminal uses this constructor to enable printing.
    public ListPatrons() {
        this.printToTerminal = true; 
    }

    // Let the caller choose whether to print the list.
    public ListPatrons(boolean printToTerminal) {
        this.printToTerminal = printToTerminal;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // Fetch the patrons for either interface.
        patrons = library.getPatrons();

        // The GUI builds its table from the stored list.
        if (!printToTerminal) {
            return;
        }

        int noOfPatrons = patrons.size();
        if (noOfPatrons == 0) {
            System.out.println("No patrons exist");
        } else if (noOfPatrons == 1) {
            System.out.println(noOfPatrons + " Patron");
        } else {
            System.out.println(noOfPatrons + " Patrons");
        }

        System.out.println("---------");
        for (Patron patron : patrons) {
            System.out.println(patron.getId() + "-" + patron.getName());
        }
        System.out.println("---------");
    }

    // Return the list fetched by execute().
    public List<Patron> getPatrons() {
        return patrons;
    }
}
