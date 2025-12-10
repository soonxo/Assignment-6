/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Due: 12/09/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Hudson Jones
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    void setUp() {
        office = new TicketingOffice("White", 20.0, 10.0);
    }

    @Test
    void testConstructor() {
        assertEquals("White", office.getColor());
        assertEquals(20.0, office.getLength(), 0.0001);
        assertEquals(10.0, office.getWidth(), 0.0001);
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
    void testSetSize() {
        office.setSize(30.0, 15.0);
        assertEquals(30.0, office.getLength(), 0.0001);
        assertEquals(15.0, office.getWidth(), 0.0001);
    }

    @Test
    void testSetColor() {
        office.setColor("Yellow");
        assertEquals("Yellow", office.getColor());
    }

    @Test
    void testSetBuildingType() {
        office.setBuildingType("VIP Ticket Office");
        assertEquals("VIP Ticket Office", office.getBuildingType());
    }

    @Test
    void testToString() {
        String result = office.toString();
        assertTrue(result.contains("White"));
        assertTrue(result.contains("20"));
        assertTrue(result.contains("10"));
        assertTrue(result.toLowerCase().contains("ticket"));
    }
}