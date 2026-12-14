package bcu.de26.librarysystem.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.beans.Transient;

import org.junit.jupiter.api.Test;

public class PatronTest {
    @Test
    void EmailTest () {
        Patron testPatron = new Patron(67, "Lakhan Chud", "07123456482", "LakhanLikesMinecraft@gmail.com");
        assertEquals("07123456482", testPatron.getPhone());
        assertEquals("LakhanLikesMinecraft@gmail.com", testPatron.getEmail());
    }
}
