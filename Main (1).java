import java.util.Scanner;

class Room {

    int roomNumber;
    String roomType;
    boolean available;

    Room(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.available = true;
    }

    public void displayRoom() {
        System.out.println(roomNumber + " - " + roomType + " - "
                + (available ? "Available" : "Booked"));
    }
}

class Booking {

    String customerName;
    Room room;

    Booking(String customerName, Room room) {
        this.customerName = customerName;
        this.room = room;
    }

    public void displayBooking() {
        System.out.println("Customer Name : " + customerName);
        System.out.println("Room Number   : " + room.roomNumber);
        System.out.println("Room Type     : " + room.roomType);
        System.out.println("----------------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Room[] rooms = {
            new Room(101, "Standard"),
            new Room(102, "Deluxe"),
            new Room(103, "Suite")
        };

        Booking[] bookings = new Booking[10];
        int bookingCount = 0;

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("   HOTEL RESERVATION SYSTEM");
            System.out.println("=================================");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            // OPTION 1 - VIEW ROOMS
            if (choice == 1) {

                System.out.println("\n===== AVAILABLE ROOMS =====");

                for (int i = 0; i < rooms.length; i++) {
                    rooms[i].displayRoom();
                }

            }

            // OPTION 2 - BOOK ROOM
            else if (choice == 2) {

                sc.nextLine();

                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Room Number (101-103): ");
                int roomNo = sc.nextInt();

                boolean found = false;

                for (int i = 0; i < rooms.length; i++) {

                    if (rooms[i].roomNumber == roomNo) {

                        found = true;

                        if (rooms[i].available) {

                            rooms[i].available = false;

                            bookings[bookingCount] = new Booking(name, rooms[i]);
                            bookingCount++;

                            System.out.println("\nBooking Successful!");
                            System.out.println("Payment Successful!");

                        } else {

                            System.out.println("\nRoom is already booked.");

                        }
                    }
                }

                if (!found) {
                    System.out.println("Invalid Room Number.");
                }

            }

            // OPTION 3 - CANCEL BOOKING
            else if (choice == 3) {

                System.out.print("Enter Room Number to Cancel: ");
                int roomNo = sc.nextInt();

                boolean found = false;

                for (int i = 0; i < bookingCount; i++) {

                    if (bookings[i] != null &&
                            bookings[i].room.roomNumber == roomNo) {

                        bookings[i].room.available = true;
                        bookings[i] = null;

                        System.out.println("\nBooking Cancelled Successfully!");

                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("No booking found for this room.");
                }

            }

            // OPTION 4 - VIEW BOOKINGS
            else if (choice == 4) {

                System.out.println("\n===== BOOKING DETAILS =====");

                boolean hasBookings = false;

                for (int i = 0; i < bookingCount; i++) {

                    if (bookings[i] != null) {

                        bookings[i].displayBooking();
                        hasBookings = true;

                    }
                }

                if (!hasBookings) {
                    System.out.println("No bookings available.");
                }

            }

            else if (choice != 5) {

                System.out.println("Invalid Choice!");

            }

        } while (choice != 5);

        System.out.println("\nThank you for using Hotel Reservation System!");

        sc.close();
    }
}