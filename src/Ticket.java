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
public class Ticket {

    private double basePrice;
    private String customerName;
    private int age;
    private DayOfWeek dayOfWeek;

    public Ticket(double basePrice, String customerName, int age, DayOfWeek dayOfWeek) {
        this.basePrice = basePrice;
        this.customerName = customerName;
        this.age = age;
        this.dayOfWeek = dayOfWeek;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getAge() {
        return age;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

     // Calculates ticket price
    public double calculatePrice() {
        double price = basePrice;

        // Day discount from enum
        double dayDiscount = dayOfWeek.getDiscount();

        // Age-based discount
        double ageDiscount = 0.0;
        if (age < 12) {
            ageDiscount = 0.10; // child
        } else if (age <= 25) {
            ageDiscount = 0.10; // student
        } else if (age >= 65) {
            ageDiscount = 0.05; // senior
        }

        // Apply combined discount
        double totalDiscountRate = dayDiscount + ageDiscount;
        if (totalDiscountRate > 0.9) {
            totalDiscountRate = 0.9;
        }

        return price * (1 - totalDiscountRate);
    }

    @Override
    public String toString() {
        return String.format(
                "Ticket [Customer: %s, Age: %d, Day: %s, Base Price: %.2f, Final Price: %.2f]",
                customerName, age, dayOfWeek, basePrice, calculatePrice()
        );
    }
}
