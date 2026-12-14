package bcu.de26.librarysystem.data;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Library;

public class LibraryData {
    
    private static final List<DataManager> dataManagers = new ArrayList<>();
    private static final List<Path> dataFiles = Arrays.asList(
        Paths.get("./resources/data/patrons.txt"),
        Paths.get("./resources/data/books.txt"),
        Paths.get("./resources/data/loans.txt")
    );
    
    // runs only once when the object gets loaded to memory
    static {
        dataManagers.add(new PatronDataManager());
        dataManagers.add(new BookDataManager());
        dataManagers.add(new LoanDataManager());
    }
    
    public static Library load() throws LibraryException, IOException {
        Library library = new Library();
        for (DataManager dm: dataManagers) {
            dm.loadData(library);
        }
        return library;
    }

    public static void store(Library library) throws IOException {
        for (DataManager dm: dataManagers) {
            dm.storeData(library);
        }
    }

    // backup and restore autosave rollback helpers

    public static Map<Path, byte[]> backup() throws IOException {
        Map<Path, byte[]> backup = new LinkedHashMap<>();
        for (Path file : dataFiles) {
            backup.put(file, Files.readAllBytes(file));
        }
        return backup;
    }

    public static void restore(Map<Path, byte[]> backup) throws IOException {
        for (Map.Entry<Path, byte[]> entry : backup.entrySet()) {
            Path file = entry.getKey();
            if (!Arrays.equals(Files.readAllBytes(file), entry.getValue())) {
                Files.write(file, entry.getValue());
            }
        }
    }
}
