package bcu.de26.librarysystem.data;

import java.io.IOException;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Library;

public class LoanDataManager implements DataManager {
    
    public final String RESOURCE = "./resources/data/loans.txt";

    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // TODO: implementation here
    }

    @Override
    public void storeData(Library library) throws IOException {
        // TODO: implementation here
    }
    
}
 