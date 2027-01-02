package bcu.de26.librarysystem.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.UIManager;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import bcu.de26.librarysystem.model.Patron;
import java.time.LocalDate;
import bcu.de26.librarysystem.commands.ListPatrons;
import bcu.de26.librarysystem.main.CommandRunner;
import bcu.de26.librarysystem.main.LibraryException;
import bcu.de26.librarysystem.model.Book;
import bcu.de26.librarysystem.model.Library;
import bcu.de26.librarysystem.model.Loan;
import bcu.de26.librarysystem.commands.ShowBookBorrower;

public class MainWindow extends JFrame implements ActionListener {

    private JMenuBar menuBar;
    private JMenu adminMenu;
    private JMenu booksMenu;
    private JMenu membersMenu;

    private JMenuItem adminExit;

    private JMenuItem booksView;
    private JMenuItem booksAdd;
    private JMenuItem booksDel;	
    private JMenuItem booksIssue;
    private JMenuItem booksReturn;

    private JMenuItem memView;
    private JMenuItem memAdd;
    private JMenuItem memDel;

    private Library library;

    public MainWindow(Library library) {

        initialize();
        this.library = library;
    } 
    
    public Library getLibrary() {
        return library;
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {

        }

        setTitle("Library Management System");

        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        //adding adminMenu menu and menu items
        adminMenu = new JMenu("Admin");
        menuBar.add(adminMenu);

        adminExit = new JMenuItem("Exit");
        adminMenu.add(adminExit);
        adminExit.addActionListener(this);

        // adding booksMenu menu and menu items
        booksMenu = new JMenu("Books");
        menuBar.add(booksMenu);

        booksView = new JMenuItem("View");
        booksAdd = new JMenuItem("Add");
        booksDel = new JMenuItem("Delete");
        booksIssue = new JMenuItem("Issue");
        booksReturn = new JMenuItem("Return");
        booksMenu.add(booksView);
        booksMenu.add(booksAdd);
        booksMenu.add(booksDel);
        booksMenu.add(booksIssue);
        booksMenu.add(booksReturn);
        for (int i = 0; i < booksMenu.getItemCount(); i++) {
            booksMenu.getItem(i).addActionListener(this);
        }

        // adding membersMenu menu and menu items
        membersMenu = new JMenu("Patrons");
        menuBar.add(membersMenu);

        memView = new JMenuItem("View");
        memAdd = new JMenuItem("Add");
        memDel = new JMenuItem("Delete");

        membersMenu.add(memView);
        membersMenu.add(memAdd);
        membersMenu.add(memDel);

        memView.addActionListener(this);
        memAdd.addActionListener(this);
        memDel.addActionListener(this);

        setSize(800, 500);

        setVisible(true);
        setAutoRequestFocus(true);
        toFront();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
/* Uncomment the following line to not terminate the console app when the window is closed */
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);        

    }	

/* Uncomment the following code to run the GUI version directly from the IDE */
//    public static void main(String[] args) throws IOException, LibraryException {
//        Library library = LibraryData.load();
//        new MainWindow(library);			
//    }



    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == adminExit) {
            System.exit(0);
        } else if (ae.getSource() == booksView) {
            displayBooks();
            
        } else if (ae.getSource() == booksAdd) {
            new AddBookWindow(this);
            
        } else if (ae.getSource() == booksDel) {
            
            
        } else if (ae.getSource() == booksIssue) {
            
            
        } else if (ae.getSource() == booksReturn) {
            
            
        } else if (ae.getSource() == memView) {
            displayPatrons();
            
        } else if (ae.getSource() == memAdd) {
            new AddPatronWindow(this);
            
        } else if (ae.getSource() == memDel) {
            
            
        }
    }

    public void displayBooks() {
        List<Book> booksList = library.getBooks();
        // headers for the table
        String[] columns = new String[]{"Title", "Author", "Pub Date", "Status"};

        Object[][] data = new Object[booksList.size()][columns.length];
        for (int i = 0; i < booksList.size(); i++) {
            Book book = booksList.get(i);
            data[i][0] = book.getTitle();
            data[i][1] = book.getAuthor();
            data[i][2] = book.getPublicationYear();
            data[i][3] = book.getStatus();
        }

        JTable table = new JTable(data, columns);
        //6.1 Listen for mouse clicks on the books table
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                //which row was clicked (-1 means no row was clicked)
                int row = table.getSelectedRow();
                if (row == -1) {
                    return; //No row was clicked so dont do anything
                }

                // conditional to check for multiple selected rows
                if (table.getSelectedRowCount()>1) {
                    return;
                }

                //rows are in the same order as the bookslist so the row number can be used to get the book from the list
                Book book = booksList.get(row);
                //only shows the popup if the book is on loan
                // run showBookBorrower command with selected book's id
                ShowBookBorrower command = new ShowBookBorrower(book.getId());
                // run command, catch and display exception in new pop up if and error is occured
                try {
                    CommandRunner.run(command, library, LocalDate.now());
                } catch (LibraryException ex) {
                    JOptionPane.showMessageDialog(MainWindow.this, ex.getMessage());
                    return;
                }
                //get loan
                Loan loan = command.getLoan();
                if (loan == null) {
                    return;
                }
                // then get patron
                Patron patron = loan.getPatron();
                // build message with loan and patron details
                String message = "Name: " + patron.getName() + "\n"
                + "Email: " + patron.getEmail() + "\n"
                + "Phone Number: " + patron.getPhone() + "\n"
                + "Due date: " + loan.getDueDate();
                // display message
                JOptionPane.showMessageDialog(
                    MainWindow.this,
                    message,
                    "Borrowed By",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
        this.getContentPane().removeAll();
        this.getContentPane().add(new JScrollPane(table));
        this.revalidate();
    }	

    public void displayPatrons() {
        // specifies not to print tot terminal, allowing for the gui operation
        ListPatrons command = new ListPatrons(false);
        // run the listPatrons command, read from the library and today's date. 
        // Date is actually useless but is a required param with commandrunner
        try {
            CommandRunner.run(command, library, LocalDate.now());
            // catch block for error handling
        } catch (LibraryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Could not display patrons", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Patron> patronList = command.getPatrons();

        String[] columns = {"ID", "Name", "Phone", "Email", "Books on loan"};

        Object[][] rows = new Object[patronList.size()][columns.length];
        for (int i = 0; i < patronList.size(); i++) {
            Patron patron = patronList.get(i);
            rows[i][0] = patron.getId();
            rows[i][1] = patron.getName();
            rows[i][2] = patron.getPhone();
            rows[i][3] = patron.getEmail();
            rows[i][4] = patron.getBooks().size();
        }

        JTable table = new JTable(rows, columns);
        table.setDefaultEditor(Object.class, null);
        this.getContentPane().removeAll();
        this.getContentPane().add(new JScrollPane(table));
        this.revalidate();
        this.repaint();
    }
}
