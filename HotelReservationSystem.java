import java.util.ArrayList;
import java.util.Scanner;

class Room {
    private int roomNumber;
    private String category;
    private double price;
    private boolean booked;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.booked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void bookRoom() {
        booked = true;
    }

    public void cancelRoom() {
        booked = false;
    }

    public void displayRoom() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Category: " + category);
        System.out.println("Price: Rs. " + price);
        System.out.println("Status: " + (booked ? "Booked" : "Available"));
    }
}

class Booking {
    private String customerName;
    private String phone;
    private int roomNumber;
    private String category;
    private double amount;

    public Booking(String customerName, String phone, int roomNumber, String category, double amount) {
        this.customerName = customerName;
        this.phone = phone;
        this.roomNumber = roomNumber;
        this.category = category;
        this.amount = amount;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void displayBooking() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Phone Number: " + phone);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Category: " + category);
        System.out.println("Amount Paid: Rs. " + amount);
    }
}

class Hotel {
    private ArrayList<Room> rooms;
    private ArrayList<Booking> bookings;

    public Hotel() {
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));
        rooms.add(new Room(302, "Suite", 4000));
    }

    public void showAllRooms() {
        System.out.println("\n===== All Rooms =====");
        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    public void showAvailableRooms() {
        System.out.println("\n===== Available Rooms =====");
        boolean found = false;

        for (Room room : rooms) {
            if (!room.isBooked()) {
                room.displayRoom();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms are available.");
        }
    }

    public void bookRoom(Scanner sc) {
        showAvailableRooms();

        System.out.print("Enter Room Number to Book: ");
        int roomNumber = sc.nextInt();
        sc.nextLine();

        Room selectedRoom = findRoom(roomNumber);

        if (selectedRoom == null) {
            System.out.println("Invalid room number.");
            return;
        }

        if (selectedRoom.isBooked()) {
            System.out.println("Room is already booked.");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.println("\n===== Payment =====");
        System.out.println("Room Price: Rs. " + selectedRoom.getPrice());
        System.out.print("Confirm Payment? (yes/no): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            selectedRoom.bookRoom();

            Booking booking = new Booking(
                    name,
                    phone,
                    selectedRoom.getRoomNumber(),
                    selectedRoom.getCategory(),
                    selectedRoom.getPrice()
            );

            bookings.add(booking);

            System.out.println("\nBooking Successful!");
            System.out.println("===== Booking Details =====");
            booking.displayBooking();
        } else {
            System.out.println("Payment cancelled. Booking failed.");
        }
    }

    public void cancelBooking(Scanner sc) {
        System.out.print("Enter Room Number to Cancel Booking: ");
        int roomNumber = sc.nextInt();

        Room room = findRoom(roomNumber);

        if (room == null) {
            System.out.println("Invalid room number.");
            return;
        }

        if (!room.isBooked()) {
            System.out.println("This room is not booked.");
            return;
        }

        room.cancelRoom();

        Booking removeBooking = null;

        for (Booking booking : bookings) {
            if (booking.getRoomNumber() == roomNumber) {
                removeBooking = booking;
                break;
            }
        }

        if (removeBooking != null) {
            bookings.remove(removeBooking);
        }

        System.out.println("Booking cancelled successfully.");
    }

    public void showBookings() {
        System.out.println("\n===== Booking Details =====");

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }

    private Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }
}

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        int choice;

        do {
            System.out.println("\n===== Hotel Reservation System =====");
            System.out.println("1. View All Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Book Room");
            System.out.println("4. Cancel Booking");
            System.out.println("5. View Booking Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    hotel.showAllRooms();
                    break;

                case 2:
                    hotel.showAvailableRooms();
                    break;

                case 3:
                    hotel.bookRoom(sc);
                    break;

                case 4:
                    hotel.cancelBooking(sc);
                    break;

                case 5:
                    hotel.showBookings();
                    break;

                case 6:
                    System.out.println("Thank you for using Hotel Reservation System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
