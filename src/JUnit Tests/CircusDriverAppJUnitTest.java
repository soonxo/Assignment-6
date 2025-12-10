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

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testSortAnimalsByAge() {
        circus.addAnimal(new Dog("DogC", 5, "Breed", "Brown"));
        circus.addAnimal(new Dog("DogA", 2, "Breed", "Black"));
        circus.addAnimal(new Dog("DogB", 4, "Breed", "White"));

        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();

        assertEquals(2, animals.get(0).getAge());
        assertEquals(4, animals.get(1).getAge());
        assertEquals(5, animals.get(2).getAge());
    }

    @Test
    void testSortAnimalsByName() {
        circus.addAnimal(new Dog("Charlie", 5, "Breed", "Brown"));
        circus.addAnimal(new Dog("Alice", 2, "Breed", "Black"));
        circus.addAnimal(new Dog("Bob", 4, "Breed", "White"));

        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();

        assertEquals("Alice", animals.get(0).getName());
        assertEquals("Bob", animals.get(1).getName());
        assertEquals("Charlie", animals.get(2).getName());
    }

    @Test
    void testSearchAnimalByName() {
        circus.addAnimal(new Dog("Buddy", 5, "Breed", "Brown"));
        circus.addAnimal(new Dog("Bella", 3, "Breed", "Black"));

        Animal found = circus.searchAnimalByName("Bella");
        assertNotNull(found);
        assertEquals("Bella", found.getName());

        Animal notFound = circus.searchAnimalByName("Ghost");
        assertNull(notFound);
    }

    @Test
    void testAddAndDisplayTickets() {
        Ticket t1 = circus.generateTicket("monday", 20.0, 10); // weekday, child
        Ticket t2 = circus.generateTicket("saturday", 20.0, 30); // weekend, adult

        List<Ticket> tickets = circus.getTickets();
        assertEquals(2, tickets.size());
        assertTrue(tickets.contains(t1));
        assertTrue(tickets.contains(t2));
    }
}