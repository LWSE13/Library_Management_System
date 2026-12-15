package bcu.de26.librarysystem.main;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Map;

import bcu.de26.librarysystem.commands.Command;
import bcu.de26.librarysystem.data.LibraryData;
import bcu.de26.librarysystem.model.Library;

public class CommandRunner {

    public static void run(Command command, Library library, LocalDate currentDate) throws LibraryException {
        if (!command.changesState()) {
            command.execute(library, currentDate);
            return;
        }

        Map<Path, byte[]> backup;
        try {
            backup = LibraryData.backup();
        } catch (IOException ex) {
            throw new LibraryException("Could not read data files: " + ex.getMessage());
        }

        command.execute(library, currentDate);

        try {
            LibraryData.store(library);
        } catch (IOException saveEx) {
            try {
                LibraryData.restore(backup);
                library.replaceWith(LibraryData.load());
            } catch (IOException | LibraryException rollbackEx) {
                throw new LibraryException("Could not save changes and rollback failed: " + rollbackEx.getMessage());
            }
            throw new LibraryException("Could not save changes, they have been undone: " + saveEx.getMessage());
        }
    }
}
