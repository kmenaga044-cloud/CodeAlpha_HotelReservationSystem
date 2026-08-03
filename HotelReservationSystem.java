import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean booked = false;
        String customerName = "";
        int roomNumber = 0;
        String roomType = "";

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Book Room");
            System.out.println("2. View Booking");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (!booked) {
                        System.out.print("Enter Customer Name: ");
                        customerName = sc.nextLine();

                        System.out.print("Enter Room Number: ");
                        roomNumber = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Room Type (Standard/Deluxe/Suite): ");
                        roomType = sc.nextLine();

                        booked = true;

                        System.out.println("\nRoom Booked Successfully!");
                    } else {
                        System.out.println("\nRoom is already booked.");
                    }
                    break;

                case 2:
                    if (booked) {
                        System.out.println("\n----- Booking Details -----");
                        System.out.println("Customer Name : " + customerName);
                        System.out.println("Room Number   : " + roomNumber);
                        System.out.println("Room Type     : " + roomType);
                    } else {
                        System.out.println("\nNo Booking Found.");
                    }
                    break;

                case 3:
                    if (booked) {
                        booked = false;
                        customerName = "";
                        roomNumber = 0;
                        roomType = "";
                        System.out.println("\nBooking Cancelled Successfully!");
                    } else {
                        System.out.println("\nNo Booking Found.");
                    }
                    break;

                case 4:
                    System.out.println("\nThank You for Using Hotel Reservation System.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("\nInvalid Choice!");
            }
        }
    }
}