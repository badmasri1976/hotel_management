package rest_inn_peace;
import java.util.ArrayList;
import java.util.Scanner;
public class HotelManagementSystem {
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Customer> customers = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        initializeRooms();
        while (true) {
            System.out.println("\n=== Welcome to \"Rest INN Peace\" Hotel ===");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = getValidInt();
            switch (choice) {
                case 1 :
                	viewAvailableRooms();
                	break;
                case 2 :
                	bookRoom();
                	break;
                case 3 :
                	cancelBooking();
                	break;
                case 4 :
                	viewBookings();
                	break;
                case 5 : {
                    System.out.println("Thank you for using Rest INN peace Hotel.");
                    System.exit(0);
                }
                default :
                	System.out.println("Invalid choice! Please try again.");
            }
        }
    }
   private static void initializeRooms() {
        rooms.add(new Room(101, "Single", 1500.0));
        rooms.add(new Room(102, "Single", 1500.0));
        rooms.add(new Room(201, "Double", 2500.0));
        rooms.add(new Room(202, "Double", 2500.0));
        rooms.add(new Room(301, "Deluxe", 4000.0));
    }
    private static void viewAvailableRooms() {
        System.out.println("\nAvailable Rooms:");
        boolean available = false;
        for (Room room : rooms) {
            if (!room.isBooked) {
                System.out.println(room);
                available = true;
            }
        }
        if (!available) {
            System.out.println("No rooms available at the moment.");
        }
    }
    private static void bookRoom() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        String phone = getValidPhone();

        System.out.println("Available rooms:");
        for (Room room : rooms) {
            if (!room.isBooked) {
                System.out.println(room);
            }
        }
        System.out.print("Enter room number to book: ");
        int roomNum = getValidInt();
        Room roomToBook = null;
        for (Room room : rooms) {
            if (room.roomNumber == roomNum) {
                roomToBook = room;
                break;
            }
        }
       if (roomToBook == null) {
            System.out.println("Room number not found.");
            return;
        }
       if (roomToBook.isBooked) {
            System.out.println("Sorry, that room is already booked.");
            return;
        }
        roomToBook.isBooked = true;
        Customer customer = new Customer(name, phone, roomToBook);
        customers.add(customer);
        System.out.println(" Booking successful!");
        System.out.println(customer);
    }
    private static void cancelBooking() {
        System.out.print("Enter your phone number to cancel booking: ");
        String phone = scanner.nextLine();

        Customer foundCustomer = null;
        for (Customer customer : customers) {
            if (customer.phone.equals(phone)) {
                foundCustomer = customer;
                break;
            }
        }
        if (foundCustomer == null) {
            System.out.println("No booking found for that phone number.");
            return;
        }
        foundCustomer.bookedRoom.isBooked = false;
        customers.remove(foundCustomer);
        System.out.println(" Booking cancelled for " + foundCustomer.name);
    }
    private static void viewBookings() {
        System.out.println("\nCurrent Bookings:");
        if (customers.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
       for (Customer customer : customers) {
            System.out.println(customer);
        }
    }
    private static String getValidPhone() {
        while (true) {
            System.out.print("Enter your 10-digit phone number: ");
            String phone = scanner.nextLine().trim();
            if (phone.matches("\\d{10}")) {
                return phone;
            } else {
                System.out.println(" Invalid phone number. Please try again.");
            }
        }
    }
   private static int getValidInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next(); 
        }
        int number = scanner.nextInt();
        scanner.nextLine(); 
        return number;
    }
}
