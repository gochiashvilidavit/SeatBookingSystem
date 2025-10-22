package com.lesson.lab;

import com.lesson.lab.controller.SeatBooking;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        SeatBooking bookingManager = new SeatBooking();

        while (true) {
            System.out.println("\n1. Add Booking\n2. Cancel Booking\n3. Update Booking\n4. Display Bookings\n5. Exit");
            System.out.print("Choose an option: ");

            int choice = -1;
            try {
                choice = keyboard.nextInt();
                keyboard.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                keyboard.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    // ✅ TODO 16: Add new booking
                    System.out.print("Enter seat number to book: ");
                    String seatToBook = keyboard.nextLine();
                    bookingManager.addNewBooking(seatToBook);
                    break;

                case 2:
                    // ✅ TODO 17: Cancel booking
                    System.out.print("Enter seat number to cancel: ");
                    String seatToCancel = keyboard.nextLine();
                    bookingManager.cancelBooking(seatToCancel);
                    break;

                case 3:
                    // ✅ TODO 18: Update booking
                    System.out.print("Enter current seat number: ");
                    String oldSeat = keyboard.nextLine();
                    System.out.print("Enter new seat number: ");
                    String newSeat = keyboard.nextLine();
                    bookingManager.updateBooking(oldSeat, newSeat);
                    break;

                case 4:
                    bookingManager.displayBookings();
                    break;

                case 5:
                    System.out.println("Exiting program.");
                    keyboard.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }
}
