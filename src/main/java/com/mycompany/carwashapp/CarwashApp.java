package com.mycompany.carwashapp;

import java.util.Scanner;

public class CarwashApp {
    private static BookedCar[] bookings = new BookedCar[20]; // Store up to 20 bookings
    private static int bookingCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            displayMenu();
            choice = getUserChoice();
            handleChoice(choice);
        } while (choice != 4);

        System.out.println("👋 Thank you for using the Car Wash Booking Service!");
    }

    // Display main menu
    private static void displayMenu() {
        System.out.println("\n====== Car Wash Booking Service ======");
        System.out.println("1. Add Booking");
        System.out.println("2. View All Bookings");
        System.out.println("3. Search Booking by Number Plate");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    // Validate menu choice input
    private static int getUserChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter 1-4.");
            scanner.next();
        }
        return scanner.nextInt();
    }

    // Handle menu choice
    private static void handleChoice(int choice) {
        scanner.nextLine(); // consume leftover newline
        switch (choice) {
            case 1:
                addBooking();
                break;
            case 2:
                viewBookings();
                break;
            case 3:
                searchBooking();
                break;
            case 4:
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // Add a new booking
    private static void addBooking() {
        if (bookingCount >= bookings.length) {
            System.out.println("⚠ Booking list is full. Cannot add more.");
            return;
        }

        System.out.print("Enter Car Model: ");
        String model = scanner.nextLine();
        System.out.print("Enter Car Color: ");
        String color = scanner.nextLine();
        System.out.print("Enter Number Plate: ");
        String numberPlate = scanner.nextLine();
        System.out.print("Enter Booking Time: ");
        String time = scanner.nextLine();

        BookedCar bookedCar = new BookedCar(model, color, numberPlate, time);
        bookings[bookingCount++] = bookedCar;

        BookingSlip slip = new BookingSlip(bookedCar);
        slip.printSlip();
        System.out.println("✅ Booking added successfully!");
    }

    // View all bookings
    private static void viewBookings() {
        if (bookingCount == 0) {
            System.out.println("No bookings yet.");
            return;
        }
        System.out.println("\n====== All Bookings ======");
        for (int i = 0; i < bookingCount; i++) {
            System.out.println((i + 1) + ". " +
                    bookings[i].getModel() + " | " +
                    bookings[i].getColor() + " | " +
                    bookings[i].getNumberPlate() + " | " +
                    bookings[i].getBookingTime());
        }
    }

    // Search booking by number plate
    private static void searchBooking() {
        System.out.print("Enter Number Plate to search: ");
        String plate = scanner.nextLine();
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getNumberPlate().equalsIgnoreCase(plate)) {
                BookingSlip slip = new BookingSlip(bookings[i]);
                slip.printSlip();
                return;
            }
        }
        System.out.println("⚠ No booking found for number plate: " + plate);
    }
}