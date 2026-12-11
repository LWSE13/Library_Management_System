package bcu.de26.librarysystem.commands;

import java.time.LocalDate;

import bcu.de26.librarysystem.gui.MainWindow;
import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Library;

public class LoadGUI implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        new MainWindow(library);
    }
    
}
 