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
import java.util.InputMismatchException;
import java.util.Scanner;

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");

                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
                        choice = validateInput(scanner);
                        validInput = true;
                    } catch (CustomInputMismatchException e) {
                        System.out.println(e.getMessage());
                        System.out.print("Please enter a valid integer option: ");
                    }
                }

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("----------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("----------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age.");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }

            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                e.printStackTrace();
            }
        }

        scanner.close();
    }

    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
            int value = scanner.nextInt();
            scanner.nextLine(); // consume newline
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // clear invalid input
            throw new CustomInputMismatchException("Invalid input. Please enter an integer.");
        }
    }

    // --- Menu helpers ---

    private static void handleAddAnimal(Circus circus, Scanner scanner) {
        System.out.println("\nSelect Animal Type:");
        System.out.println("1. Dog");
        System.out.println("2. Horse");
        System.out.println("3. Bird");
        System.out.println("4. Lion");
        System.out.print("Enter your choice: ");

        int type = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter animal name: ");
        String name = scanner.nextLine();

        System.out.print("Enter animal age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter animal species: ");
        String species = scanner.nextLine();

        System.out.print("Enter animal color: ");
        String color = scanner.nextLine();

        Animal animal = null;
        switch (type) {
            case 1:
                animal = new Dog(name, age, species, color);
                break;
            case 2:
                animal = new Horse(name, age, species, color);
                break;
            case 3:
                animal = new Bird(name, age, species, color);
                break;
            case 4:
                animal = new Lion(name, age, species, color);
                break;
            default:
                System.out.println("Invalid animal type. Animal not added.");
                return;
        }

        circus.addAnimal(animal);
        System.out.println("Animal added: " + animal);
    }

    private static void handleAddPerson(Circus circus, Scanner scanner) {
        System.out.println("\nSelect Person Type:");
        System.out.println("1. Clerk");
        System.out.println("2. Acrobatic");
        System.out.print("Enter your choice: ");

        int type = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter years worked: ");
        int yearsWorked = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter job description: ");
        String job = scanner.nextLine();

        Person person;
        if (type == 1) {
            person = new Clerk(name, age, yearsWorked, job);
        } else if (type == 2) {
            person = new Acrobatic(name, age, yearsWorked, job);
        } else {
            System.out.println("Invalid person type. Person not added.");
            return;
        }

        circus.addPerson(person);
        System.out.println("Person added:\n" + person);
    }

    private static void handleAddBuilding(Circus circus, Scanner scanner) {
        System.out.println("\nSelect Building Type:");
        System.out.println("1. Arena");
        System.out.println("2. Ticketing Office");
        System.out.print("Enter your choice: ");

        int type = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter building color: ");
        String color = scanner.nextLine();

        System.out.print("Enter building length: ");
        double length = scanner.nextDouble();

        System.out.print("Enter building width: ");
        double width = scanner.nextDouble();
        scanner.nextLine();

        Building building;
        if (type == 1) {
            building = new Arena(color, length, width);
        } else if (type == 2) {
            building = new TicketingOffice(color, length, width);
        } else {
            System.out.println("Invalid building type. Building not added.");
            return;
        }

        circus.addBuilding(building);
        System.out.println("Building added: " + building);
    }

    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = scanner.nextInt();
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("Enter your choice: ");
            int customerTypeChoice = scanner.nextInt();
            scanner.nextLine();

            double customerDiscount = 0;
            String customerTypeName = "";
            switch (customerTypeChoice) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerDiscount = 0.0;
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Defaulting to adult.");
                    customerTypeName = "adult";
                    customerDiscount = 0.0;
                    break;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("Enter your choice: ");
            int seatChoice = scanner.nextInt();
            scanner.nextLine();

            double seatMultiplier = 1.0;
            double seatDiscount = 0.0;

            switch (seatChoice) {
                case 1:
                    seatMultiplier = 1.0;
                    seatDiscount = 0.0;
                    break;
                case 2:
                    seatMultiplier = 2.0; // double price
                    seatDiscount = 0.0;
                    break;
                case 3:
                    seatMultiplier = 1.0;
                    seatDiscount = 0.05; // 5% discount
                    break;
                default:
                    System.out.println("Invalid seat location. Defaulting to lower level.");
                    seatMultiplier = 1.0;
                    seatDiscount = 0.0;
                    break;
            }

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = scanner.nextInt();
            scanner.nextLine();

            // Calculate discounts and final batch total
            double totalDiscountRate = dayDiscount + customerDiscount + seatDiscount;
            if (totalDiscountRate > 0.9) {
                totalDiscountRate = 0.9; // safety cap
            }

            double pricePerTicket = basePrice * seatMultiplier * (1 - totalDiscountRate);
            double batchTotal = pricePerTicket * numberOfTickets;
            totalAmount += batchTotal;

            // Append details line (match sample output style)
            ticketDetails.append(
                    String.format(
                            "%d %s $%.2f (Day: %s, Day Discount: %.0f%%",
                            numberOfTickets,
                            customerTypeName,
                            batchTotal,
                            selectedDay,
                            dayDiscount * 100
                    )
            );
            if (customerDiscount > 0) {
                ticketDetails.append(
                        String.format(", Customer Type Discount: %.0f%%", customerDiscount * 100)
                );
            }
            ticketDetails.append(")\n");

            // Ask if user wants to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine();
            addMoreTickets = response.equalsIgnoreCase("y");
        }

        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails.toString());
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("\nEnjoy the show!");
    }
}