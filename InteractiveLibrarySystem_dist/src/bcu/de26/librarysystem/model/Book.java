package bcu.de26.librarysystem.model;

import java.time.LocalDate;

import bcu.de26.librarysystem.main.LibraryException;

public class Book {
    
    private int id;
    private String title;
    private String author;
    private String publisher;
    private String publicationYear;

    private Loan loan;

    public Book(int id, String title, String author, String publicationYear) {
        this(id, title, author, "", publicationYear);
    }

    public Book(int id, String title, String author, String publisher, String publicationYear) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
    }

    public int getId() {
        return id;
    } 

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }
	
    public String getDetailsShort() {
        return "Book #" + id + " - " + title;
    }

    public String getDetailsLong() {
        StringBuilder sb = new StringBuilder();
        sb.append("Book #").append(id).append("\n");
        sb.append("Title: ").append(title).append("\n");
        sb.append("Author: ").append(author).append("\n");
        if (publisher != null && !publisher.isEmpty()) {
            sb.append("Publisher: ").append(publisher).append("\n");
        }
        sb.append("Publication Year: ").append(publicationYear).append("\n");
        sb.append("Status: ").append(getStatus());
        if (isOnLoan()) {
            sb.append("\nDue Date: ").append(getDueDate());
        }
        return sb.toString();
    }
    
    public boolean isOnLoan() {
        return (loan != null);
    }
    
    public String getStatus() {
        if (isOnLoan()) {
            return "On loan";
        } else {
            return "Available";
        }
    }

    public LocalDate getDueDate() {
        if (loan != null) {
            return loan.getDueDate();
        } else {
            return null;
        }
    }
    
    public void setDueDate(LocalDate dueDate) throws LibraryException {
        if (!isOnLoan()) {
            throw new LibraryException("This book is not on loan.");
        }
        loan.setDueDate(dueDate);
    }

    public Loan getLoan() {
        return loan;
    }

    public void setLoan(Loan loan) {
        this.loan = loan;
    }

    public void returnToLibrary() {
        loan = null;
    }
}
