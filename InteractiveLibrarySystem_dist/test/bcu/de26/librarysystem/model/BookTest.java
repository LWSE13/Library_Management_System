package bcu.de26.librarysystem.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class BookTest {
    @Test 
    void PublisherTest() {
        Book book = new Book(16, "Berserk Deluxe Volume 1", "Kentaro Miura", "Dark Horse Comics", "2019");

        assertEquals("Dark Horse Comics", book.getPublisher());
        assertEquals("2019", book.getPublicationYear());
    }
}
