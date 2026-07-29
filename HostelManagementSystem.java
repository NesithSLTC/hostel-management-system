import java.util.List;
import java.util.Scanner;

public class HostelManagementSystem {

    private LoginSystem loginSystem;
    private ResidentLinkedList residents;
    private RoomArray rooms;
    private BookingQueue bookingQueue;
    private int nextBookingId;
    private String currentStudentUsername; // tracks who is currently logged in as a student

    public HostelManagementSystem() {
        loginSystem = new LoginSystem();
        residents = new ResidentLinkedList();
        rooms = new RoomArray(10);
        bookingQueue = new BookingQueue();
        nextBookingId = 1;

        setupSampleRooms();
    }

    private void setupSampleRooms() {
        rooms.addRoom(new Room(101, "A", 2));
        rooms.addRoom(new Room(102, "A", 2));
        rooms.addRoom(new Room(103, "A", 3));
        rooms.addRoom(new Room(201, "B", 2));
        rooms.addRoom(new Room(202, "B", 2));
        rooms.addRoom(new Room(203, "B", 3));
    }

    public static void main(String[] args) {
        HostelManagementSystem system = new HostelManagementSystem();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Hostel Management System ===");

        while (true) {
            System.out.println("\n1. Student login / register");
            System.out.println("2. Admin login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter username: ");
                    String username = scanner.nextLine().trim();
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine().trim();
                    system.loginSystem.studentLogin(username, name);
                    system.currentStudentUsername = username;
                    system.studentMenu(scanner);
                    break;

                case "2":
                    System.out.print("Admin username: ");
                    String adminUser = scanner.nextLine().trim();
                    System.out.print("Admin password: ");
                    String adminPass = scanner.nextLine().trim();
                    if (system.loginSystem.adminLogin(adminUser, adminPass)) {
                        system.adminMenu(scanner);
                    }
                    break;

                case "3":
                    System.out.println("Exiting. Goodbye.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }


    private void studentMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Student menu (" + currentStudentUsername + ") ---");
            System.out.println("1. Submit booking request");
            System.out.println("2. Logout");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    submitBookingRequest();
                    break;

                case "2":
                    loginSystem.studentLogout(currentStudentUsername);
                    currentStudentUsername = null;
                    return;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    private void submitBookingRequest() {
        if (currentStudentUsername == null) {
            System.out.println("Please log in as a student first (option 1).");
            return;
        }
        String name = loginSystem.getStudentName(currentStudentUsername);
        bookingQueue.enqueueBooking(new BookingRequest(nextBookingId, currentStudentUsername, name));
        System.out.println("Booking #" + nextBookingId + " submitted for " + name + " ('" + currentStudentUsername + "').");
        nextBookingId++;
    }

    private void adminMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Admin menu ---");
            System.out.println("1. View all registered students");
            System.out.println("2. View session history");
            System.out.println("3. Resident management");
            System.out.println("4. Room allocation");
            System.out.println("5. Booking and waiting list");
            System.out.println("6. Log out of admin");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    loginSystem.printAllStudents();
                    break;

                case "2":
                    loginSystem.printSessionHistory();
                    break;

                case "3":
                    residentMenu(scanner);
                    break;

                case "4":
                    roomMenu(scanner);
                    break;

                case "5":
                    bookingMenu(scanner);
                    break;

                case "6":
                    System.out.println("Admin logged out.");
                    return;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    private void residentMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Resident management ---");
            System.out.println("1. Add resident");
            System.out.println("2. View all residents");
            System.out.println("3. Search resident by ID");
            System.out.println("4. Remove resident");
            System.out.println("5. Back");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Resident ID (username): ");
                    String id = scanner.nextLine().trim();

                    String residentName;
                    if (loginSystem.isRegisteredStudent(id)) {
                        residentName = loginSystem.getStudentName(id);
                        System.out.println("Registered student found: " + residentName);
                    } else {
                        System.out.print("Note: '" + id + "' is not a registered student login, " +
                                         "do you want to add this student manually? (yes/no): ");
                        String answer = scanner.nextLine().trim().toLowerCase();
                        if (!answer.equals("yes") && !answer.equals("y")) {
                            System.out.println("Cancelled.");
                            break;
                        }
                        System.out.print("Name: ");
                        residentName = scanner.nextLine().trim();
                    }

                    System.out.print("Contact: ");
                    String contact = scanner.nextLine().trim();
                    System.out.print("Check-out date (e.g. 2026-12-15): ");
                    String checkOutDate = scanner.nextLine().trim();
                    residents.addResident(new Resident(id, residentName, contact, checkOutDate));
                    System.out.println("Resident added.");
                    break;

                case "2":
                    System.out.println("\n--- All residents ---");
                    residents.traverse();
                    break;

                case "3":
                    System.out.print("Enter resident ID: ");
                    Resident found = residents.searchResident(scanner.nextLine().trim());
                    System.out.println(found != null ? found : "Resident not found.");
                    break;

                case "4":
                    System.out.print("Enter resident ID to remove: ");
                    boolean removed = residents.removeResident(scanner.nextLine().trim());
                    System.out.println(removed ? "Resident removed." : "Resident not found.");
                    break;

                case "5":
                    return;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }


    private void roomMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Room allocation ---");
            System.out.println("1. View all rooms");
            System.out.println("2. Search room by number");
            System.out.println("3. Find next available room");
            System.out.println("4. Allocate room manually");
            System.out.println("5. Release room");
            System.out.println("6. Back");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n--- All rooms ---");
                    for (int i = 0; i < rooms.size(); i++) {
                        printRoomWithOccupants(rooms.getRoomAt(i));
                    }
                    break;

                case "2":
                    System.out.print("Enter room number: ");
                    int roomNo = Integer.parseInt(scanner.nextLine().trim());
                    Room room = rooms.findRoomByNumber(roomNo);
                    if (room != null) {
                        printRoomWithOccupants(room);
                    } else {
                        System.out.println("Room not found.");
                    }
                    break;

                case "3":
                    Room available = rooms.findAvailableRoom();
                    System.out.println(available != null ? available : "No rooms available.");
                    break;

                case "4":
                    System.out.print("Room number to allocate: ");
                    int allocNo = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Resident ID to assign: ");
                    String residentId = scanner.nextLine().trim();
                    if (rooms.allocateRoom(allocNo)) {
                        residents.updateRoom(residentId, allocNo);
                        System.out.println("Room " + allocNo + " allocated to '" + residentId + "'.");
                    } else {
                        System.out.println("Could not allocate room (not found or full).");
                    }
                    break;

                case "5":
                    System.out.print("Room number to release: ");
                    int relNo = Integer.parseInt(scanner.nextLine().trim());
                    boolean released = rooms.releaseRoom(relNo);
                    System.out.println(released ? "Room " + relNo + " released." : "Could not release room.");
                    break;

                case "6":
                    return;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }


    private void printRoomWithOccupants(Room room) {
        System.out.println(room);
        List<Resident> occupants = residents.findResidentsByRoom(room.getRoomNumber());
        if (occupants.isEmpty()) {
            System.out.println("    No residents currently assigned.");
        } else {
            for (Resident r : occupants) {
                System.out.println("    - " + r.getResidentId() + " (check-out: " + r.getCheckOutDate() + ")");
            }
        }
    }

    private void bookingMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Booking and waiting list ---");
            System.out.println("1. Process next booking");
            System.out.println("2. View booking queue");
            System.out.println("3. Back");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    processNextBooking();
                    break;

                case "2":
                    System.out.println("\n--- Pending bookings ---");
                    bookingQueue.displayQueue();
                    break;

                case "3":
                    return;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    private void processNextBooking() {
        if (bookingQueue.isEmpty()) {
            System.out.println("No pending bookings to process.");
            return;
        }

        BookingRequest request = bookingQueue.dequeueBooking();
        System.out.println("Processing " + request);

        Room room = rooms.findAvailableRoom();
        if (room == null) {
            System.out.println("No rooms available right now. Resident remains unassigned.");
            return;
        }

        room.addOccupant();
        Resident resident = residents.searchResident(request.getResidentId());
        if (resident != null) {
            resident.setRoomNumber(room.getRoomNumber());
        } else {
            System.out.println("Note: no resident record found for " + request.getResidentName() +
                               " ('" + request.getResidentId() + "'); room allocated without an updated resident record.");
        }

        System.out.println("Booking #" + request.getBookingId() + " -> allocated Room " +
                           room.getRoomNumber() + " to " + request.getResidentName() +
                           " ('" + request.getResidentId() + "').");
    }
}
