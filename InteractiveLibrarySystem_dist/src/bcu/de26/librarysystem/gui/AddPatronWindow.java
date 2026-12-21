package bcu.de26.librarysystem.gui;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.time.LocalDate;
import bcu.de26.librarysystem.commands.AddPatron;
import bcu.de26.librarysystem.main.CommandRunner;
import bcu.de26.librarysystem.main.LibraryException;
public class AddPatronWindow {
    public AddPatronWindow(MainWindow mainWindow) {
        // Create a text field for each detail the form collects.
        JTextField nameField = new JTextField(20);
        JTextField phoneField = new JTextField(20);
        JTextField emailField = new JTextField(20);
        // displays each label followed by its text field.
        Object[] form = {
            "Name", nameField, 
            "Phone", phoneField,
            "Email", emailField
        };
        
        // Show the form and record how the user closes the dialog.
        int choice = JOptionPane.showConfirmDialog(
            mainWindow, form, "Add Patron", JOptionPane.OK_CANCEL_OPTION
        );
        
        // Read the entered values and prepare the command when the user clicks OK.
        if (choice == JOptionPane.OK_OPTION) {
            AddPatron command = new AddPatron(
                nameField.getText(), phoneField.getText(), emailField.getText());

            try {
                // The runner executes the command and saves the updated library.
                CommandRunner.run(command, mainWindow.getLibrary(), LocalDate.now());
                // Show the new patron in the table after the save succeeds.
                mainWindow.displayPatrons();
            } catch (LibraryException ex) {
                // Show the error message returned by the command runner.
                JOptionPane.showMessageDialog(
                    mainWindow, ex.getMessage(), "Could not add patron",
                JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

