import java.util.Scanner;
import java.util.ArrayList;

class Room {
    int roomNumber;
    String category;
    double price;
    boolean available;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.available = true;
    }

    void displayRoom() {
        System.out.println(
            "Room: " + roomNumber +
            " | Category: " + category +
            " | Price: Rs. " + price +
            " | Available: " + available
        );
    }
}

class Booking {
    int bookingId;
    String customerName;
    Room room;
    int days;
    double totalAmount;

    Booking(int bookingId, String customerName,
            Room room, int days) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
        this.days = days;
        this.totalAmount = room.price * days;
    }

    void displayBooking() {
        System.out.println("\nBooking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Room Number: " + room.roomNumber);
        System.out.println("Category: " + room.category);
        System.out.println("Days: " + days);
        System.out.println("Total Amount: Rs. " + totalAmount);
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    static Scanner input = new Scanner(System.in);

    static int nextBookingId = 1001;

    public static void main(String[] args) {


        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Search Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    searchRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        input.close();
    }

    static void searchRooms() {
        System.out.println("\nAvailable Rooms:");

        for (Room room : rooms) {
            if (room.available) {
                room.displayRoom();
            }
        }
    }

    static void bookRoom() {

        searchRooms();

        System.out.print("Enter room number: ");
        int roomNumber = input.nextInt();

        Room selectedRoom = null;

        for (Room room : rooms) {
            if (room.roomNumber == roomNumber &&
                room.available) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room not available.");
            return;
        }

        input.nextLine();

        System.out.print("Enter customer name: ");
        String customerName = input.nextLine();

        System.out.print("Enter number of days: ");
        int days = input.nextInt();

        if (days <= 0) {
            System.out.println("Invalid number of days.");
            return;
        }

        double total = selectedRoom.price * days;

        System.out.println("Total payment: Rs. " + total);
        System.out.print("Confirm payment? (1=Yes, 2=No): ");
        int payment = input.nextInt();

        if (payment == 1) {

            Booking booking = new Booking(
                nextBookingId++,
                customerName,
                selectedRoom,
                days
            );

            bookings.add(booking);
            selectedRoom.available = false;

            System.out.println("Payment successful!");
            System.out.println("Room booked successfully!");

            booking.displayBooking();

        } else {
            System.out.println("Booking cancelled.");
        }
    }

    static void cancelBooking() {

        System.out.print("Enter booking ID: ");
        int bookingId = input.nextInt();

        for (Booking booking : bookings) {

            if (booking.bookingId == bookingId) {

                booking.room.available = true;
                bookings.remove(booking);

                System.out.println("Booking cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking not found.");
    }

    static void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }
}
