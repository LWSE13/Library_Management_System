package bcu.de26.librarysystem.commands;
import java.util.List;
import bcu.de26.librarysystem.model.Patron;
import java.time.LocalDate;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Library;

public class ListPatrons implements Command{
    
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        List<Patron> patrons = library.getPatrons();
        int noOfPatrons = (patrons.size());
        if (noOfPatrons == 0) {
            System.out.println("No patrons exist");
        } else if (noOfPatrons == 1) {
            System.out.println(noOfPatrons + " Patron");
        } else {
            System.out.println(noOfPatrons + " Patrons");
        }
        System.out.println("---------");
        for (Patron Patron : patrons) {
            System.out.println(Patron.getId() + "-" + Patron.getName());
        }
        System.out.println("---------");
    }
}
