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
import java.util.ArrayList;
import java.util.List;

public class Circus {

    private ArrayList<Animal> animals;
    private ArrayList<Person> persons;
    private ArrayList<Building> buildings;
    private ArrayList<Ticket> tickets;

    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
        tickets = new ArrayList<>();
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void displayAllAnimals() {
        if (animals.isEmpty()) {
            System.out.println("No animals in the circus.");
        } else {
            for (Animal a : animals) {
                System.out.println(a);
            }
        }
    }

    public void addPerson(Person person) {
        persons.add(person);
    }

    public void displayAllPersons() {
        if (persons.isEmpty()) {
            System.out.println("No persons in the circus.");
        } else {
            for (Person p : persons) {
                System.out.println(p);
            }
        }
    }

    public void addBuilding(Building building) {
        buildings.add(building);
    }

    public void displayAllBuildings() {
        if (buildings.isEmpty()) {
            System.out.println("No buildings in the circus.");
        } else {
            for (Building b : buildings) {
                System.out.println(b);
            }
        }
    }

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public void displayAllTickets() {
        if (tickets.isEmpty()) {
            System.out.println("No tickets generated.");
        } else {
            for (Ticket t : tickets) {
                System.out.println(t);
            }
        }
    }
    public Ticket generateTicket(String day, double basePrice, int age) {
        // Convert input day to enum
        DayOfWeek dayEnum = null;
        try {
            dayEnum = DayOfWeek.valueOf(day.toUpperCase());
        } catch (IllegalArgumentException e) {
            // default if invalid
            dayEnum = DayOfWeek.MONDAY;
        }

        Ticket ticket = new Ticket(basePrice, "Customer", age, dayEnum);
        tickets.add(ticket);
        return ticket;
    }

    // sort

    public void sortAnimalsByAge() {
        // selection sort by age
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Animal temp = animals.get(i);
                animals.set(i, animals.get(minIndex));
                animals.set(minIndex, temp);
            }
        }
    }

    public void sortAnimalsByName() {
        // selection sort by name
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                String nameJ = animals.get(j).getName();
                String nameMin = animals.get(minIndex).getName();
                if (nameJ.compareToIgnoreCase(nameMin) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Animal temp = animals.get(i);
                animals.set(i, animals.get(minIndex));
                animals.set(minIndex, temp);
            }
        }
    }

    // search

    public Animal searchAnimalByName(String name) {
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name)) {
                System.out.println("Animal found: " + a);
                return a;
            }
        }
        System.out.println("Animal not found: " + name);
        return null;
    }

    // getters

    public List<Animal> getAnimals() {
        return animals;
    }

    public List<Person> getPersons() {
        return persons;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }
}