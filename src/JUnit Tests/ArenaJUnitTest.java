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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor());
        assertEquals(100.0, arena.getLength(), 0.0001);
        assertEquals(50.0, arena.getWidth(), 0.0001);
        assertEquals("Arena", arena.getBuildingType());
    }

    @Test
    void testSetColor() {
        arena.setColor("Red");
        assertEquals("Red", arena.getColor());
    }

    @Test
    void testSetBuildingType() {
        arena.setBuildingType("Main Arena");
        assertEquals("Main Arena", arena.getBuildingType());
    }

    @Test
    void testToString() {
        String result = arena.toString();
        assertTrue(result.contains("Blue"));
        assertTrue(result.contains("100"));
        assertTrue(result.contains("50"));
        assertTrue(result.toLowerCase().contains("arena"));
    }
}
