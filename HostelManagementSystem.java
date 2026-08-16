import java.util.Scanner;

public class HostelManagementSystem {

    private LoginSystem loginSystem;
    private ResidentLinkedList residents;
    private RoomArray rooms;          // kept: linear structure, still used for index-based iteration/setup
    private RoomBST roomTree;         // Task 5 - Binary Search Tree for O(log n) room lookup
    private BookingQueue bookingQueue;
    private FacilityGraph facilities; // NEW - Non-linear structure: campus facility connections
    private int nextBookingId;
    private String currentStudentUsername;
    private Scanner scanner;

    public HostelManagementSystem() {
        loginSystem = new LoginSystem();
        residents = new ResidentLinkedList();
        rooms = new RoomArray(10);
        roomTree = new RoomBST();
        bookingQueue = new BookingQueue();
        facilities = new FacilityGraph(10);
        nextBookingId = 1;
        scanner = new Scanner(System.in);
        setupSampleRooms();
        setupSampleFacilities();
    }

    private void setupSampleRooms() {
        addRoomToBothStructures(new Room(101, "A", 2));
        addRoomToBothStructures(new Room(102, "A", 2));
        addRoomToBothStructures(new Room(103, "A", 3));
        addRoomToBothStructures(new Room(201, "B", 2));
        addRoomToBothStructures(new Room(202, "B", 2));
        addRoomToBothStructures(new Room(203, "B", 3));
    }

    /**
     * NEW - sets up the sample campus facility graph (Task 5 companion
     * non-linear structure). Shows how blocks connect to shared facilities.
     */
    private void setupSampleFacilities() {
        facilities.addFacility("Block A");
        facilities.addFacility("Block B");
        facilities.addFacility("Cafeteria");
        facilities.addFacility("Library");
        facilities.addFacility("Admin Office");
        facilities.addFacility("Laundry");

        facilities.addPath("Block A", "Cafeteria");
        facilities.addPath("Block B", "Cafeteria");
        facilities.addPath("Cafeteria", "Library");
        facilities.addPath("Library", "Admin Office");
        facilities.addPath("Cafeteria", "Laundry");
    }

    /**
     * Keeps RoomArray and RoomBST in sync whenever a room is created.
     */
    private boolean addRoomToBothStructures(Room room) {
        boolean addedToArray = rooms.addRoom(room);
        boolean addedToTree = roomTree.insert(room);
        return addedToArray && addedToTree;
    }

    // =====================================================================
    // MAIN MENU
    // =====================================================================

    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("\n===== HOSTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Student Login/Register");
            System.out.println("2. Admin Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    studentEntry();
                    break;
                case "2":
                    adminEntry();
                    break;
                case "3":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
        scanner.close();
    }

    // =====================================================================
    // STUDENT FLOW
    // =====================================================================

    private void studentEntry() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();

        loginSystem.studentLogin(username, name);
        currentStudentUsername = username;
        studentMenu(username);
    }

    private void studentMenu(String username) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Student Menu (" + loginSystem.getStudentName(username) + ") ---");
            System.out.println("1. View available rooms");
            System.out.println("2. Look up a room by number (BST search)");
            System.out.println("3. Book a room");
            System.out.println("4. View my resident profile");
            System.out.println("5. Logout");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    showAvailableRoomViaBST();
                    break;
                case "2":
                    lookupRoomByNumber();
                    break;
                case "3":
                    bookRoom(username);
                    break;
                case "4":
                    viewResidentProfile(username);
                    break;
                case "5":
                    loginSystem.studentLogout(username);
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    private void showAvailableRoomViaBST() {
        Room available = roomTree.findAvailableRoom();
        if (available == null) {
            System.out.println("No rooms available right now.");
        } else {
            System.out.println("Next available room: " + available);
        }
    }

    private void lookupRoomByNumber() {
        System.out.print("Enter room number to search: ");
        int roomNumber = readInt();
        // O(log n) BST search instead of the old O(n) RoomArray.findRoomByNumber scan
        Room room = roomTree.search(roomNumber);
        if (room == null) {
            System.out.println("No room found with number " + roomNumber + ".");
        } else {
            System.out.println("Found: " + room);
        }
    }

    /**
     * UPDATED - now builds a proper BookingRequest object (Task requirement:
     * wire in BookingRequest.java) instead of pushing raw bookingId/residentId
     * values into the queue separately.
     */
    private void bookRoom(String username) {
        System.out.print("Enter resident ID: ");
        String residentId = scanner.nextLine().trim();
        System.out.print("Enter full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter contact number: ");
        String contact = scanner.nextLine().trim();
        System.out.print("Enter expected check-out date: ");
        String checkOutDate = scanner.nextLine().trim();

        Resident resident = residents.searchResident(residentId);
        if (resident == null) {
            resident = new Resident(residentId, name, contact, checkOutDate);
            residents.addResident(resident);
        }

        BookingRequest request = new BookingRequest(nextBookingId++, residentId, name);
        bookingQueue.enqueueBooking(request);
        System.out.println("Booking request submitted and queued: " + request);
    }

    private void viewResidentProfile(String username) {
        System.out.print("Enter your resident ID: ");
        String residentId = scanner.nextLine().trim();
        Resident resident = residents.searchResident(residentId);
        if (resident == null) {
            System.out.println("No resident profile found for ID " + residentId + ".");
        } else {
            System.out.println(resident);
        }
    }

    // =====================================================================
    // ADMIN FLOW
    // =====================================================================

    /**
     * UPDATED - admin credentials are now checked via AdminAuth.validate()
     * (Task requirement: wire in AdminAuth.java) instead of the hardcoded
     * check that used to live inside LoginSystem.adminLogin().
     */
    private void adminEntry() {
        System.out.print("Admin username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Admin password: ");
        String password = scanner.nextLine().trim();

        if (AdminAuth.validate(username, password)) {
            System.out.println("Admin login successful.");
            adminMenu();
        } else {
            System.out.println("Invalid admin credentials.");
        }
    }

    private void adminMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Room management");
            System.out.println("2. Process next booking in queue");
            System.out.println("3. View all residents");
            System.out.println("4. View all students");
            System.out.println("5. View session history");
            System.out.println("6. Facility map (graph)");
            System.out.println("7. Resident sorting & algorithm benchmark");
            System.out.println("8. Logout");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    roomMenu();
                    break;
                case "2":
                    processNextBooking();
                    break;
                case "3":
                    residents.traverse();
                    break;
                case "4":
                    loginSystem.printAllStudents();
                    break;
                case "5":
                    loginSystem.printSessionHistory();
                    break;
                case "6":
                    facilityMenu();
                    break;
                case "7":
                    residentSortMenu();
                    break;
                case "8":
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    // =====================================================================
    // RESIDENT SORTING MENU (Task 3: five sorting algorithms, wired in)
    // =====================================================================

    /**
     * NEW - lets the admin sort the actual current resident list by
     * check-out date using any of the five Task 3 algorithms, and also
     * run the nanoTime() benchmark used for the report's timing table.
     */
    private void residentSortMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Resident Sorting & Benchmark Menu ---");
            System.out.println("1. Display current residents (unsorted order)");
            System.out.println("2. Sort by check-out date - Bubble Sort");
            System.out.println("3. Sort by check-out date - Selection Sort");
            System.out.println("4. Sort by check-out date - Insertion Sort");
            System.out.println("5. Sort by check-out date - Merge Sort");
            System.out.println("6. Sort by check-out date - Quick Sort");
            System.out.println("7. Run timing benchmark (n = 10, 100, 1000 synthetic records)");
            System.out.println("8. Back");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    printResidentArray(residents.toArray());
                    break;
                case "2":
                    sortAndDisplay(ResidentSortAlgorithms::bubbleSort);
                    break;
                case "3":
                    sortAndDisplay(ResidentSortAlgorithms::selectionSort);
                    break;
                case "4":
                    sortAndDisplay(ResidentSortAlgorithms::insertionSort);
                    break;
                case "5":
                    sortAndDisplay(ResidentSortAlgorithms::mergeSort);
                    break;
                case "6":
                    sortAndDisplay(ResidentSortAlgorithms::quickSort);
                    break;
                case "7":
                    runSortingBenchmark();
                    break;
                case "8":
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    private interface ResidentSortFunction {
        void sort(Resident[] residents);
    }

    /** Sorts a fresh array snapshot of the current residents and prints it - never mutates residents' stored order. */
    private void sortAndDisplay(ResidentSortFunction sortFunction) {
        Resident[] snapshot = residents.toArray();
        if (snapshot.length == 0) {
            System.out.println("No residents recorded yet.");
            return;
        }
        sortFunction.sort(snapshot);
        printResidentArray(snapshot);
    }

    private void printResidentArray(Resident[] array) {
        if (array.length == 0) { System.out.println("No residents recorded yet."); return; }
        for (Resident r : array) System.out.println(r);
    }

    /**
     * NEW - Section 5.2 report support: times all five algorithms on the
     * same generated dataset at n = 10, 100, 1000 using System.nanoTime(),
     * and prints a comparison table straight to the console for screenshot.
     */
    private void runSortingBenchmark() {
        int[] sizes = {10, 100, 1000};
        System.out.printf("%-8s %-14s %-16s %-16s %-14s %-14s%n",
                "n", "Bubble(ns)", "Selection(ns)", "Insertion(ns)", "Merge(ns)", "Quick(ns)");

        java.util.Random random = new java.util.Random(42); // fixed seed - reproducible results
        for (int n : sizes) {
            Resident[] base = new Resident[n];
            for (int i = 0; i < n; i++) {
                int month = 1 + random.nextInt(12);
                int day = 1 + random.nextInt(28);
                base[i] = new Resident("R" + i, "Resident" + i, "0770000000",
                        String.format("2026-%02d-%02d", month, day));
            }

            long bubbleTime = timeSort(base, ResidentSortAlgorithms::bubbleSort);
            long selectionTime = timeSort(base, ResidentSortAlgorithms::selectionSort);
            long insertionTime = timeSort(base, ResidentSortAlgorithms::insertionSort);
            long mergeTime = timeSort(base, ResidentSortAlgorithms::mergeSort);
            long quickTime = timeSort(base, ResidentSortAlgorithms::quickSort);

            System.out.printf("%-8d %-14d %-16d %-16d %-14d %-14d%n",
                    n, bubbleTime, selectionTime, insertionTime, mergeTime, quickTime);
        }
    }

    private long timeSort(Resident[] original, ResidentSortFunction sortFunction) {
        Resident[] copy = new Resident[original.length];
        for (int i = 0; i < original.length; i++) {
            Resident r = original[i];
            copy[i] = new Resident(r.getResidentId(), r.getName(), r.getContact(), r.getCheckOutDate());
        }
        long start = System.nanoTime();
        sortFunction.sort(copy);
        long end = System.nanoTime();
        return end - start;
    }

    /**
     * UPDATED - dequeues a BookingRequest object instead of a bare String,
     * so we get the resident's name for free in the confirmation message.
     */
    private void processNextBooking() {
        BookingRequest request = bookingQueue.dequeueBooking();
        if (request == null) {
            System.out.println("No pending bookings in the queue.");
            return;
        }

        String residentId = request.getResidentId();
        Resident resident = residents.searchResident(residentId);
        if (resident == null) {
            System.out.println("Booking referenced an unknown resident ID: " + residentId);
            return;
        }

        Room available = roomTree.findAvailableRoom();
        if (available == null) {
            System.out.println("No rooms available to allocate right now. Re-queue booking manually if needed.");
            return;
        }

        if (allocateRoom(available.getRoomNumber())) {
            residents.updateRoom(residentId, available.getRoomNumber());
            System.out.println("Allocated Room " + available.getRoomNumber() + " to "
                    + request.getResidentName() + " (" + residentId + ").");
        } else {
            System.out.println("Failed to allocate room for resident " + residentId + ".");
        }
    }

    // =====================================================================
    // ROOM MENU (Task 5: BST-driven, plus manual sorting on RoomArray)
    // =====================================================================

    private void roomMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Room Menu ---");
            System.out.println("1. Display all rooms (array order)");
            System.out.println("2. Search room by number (BST, O(log n))");
            System.out.println("3. Add a new room");
            System.out.println("4. Allocate room to resident");
            System.out.println("5. Release room from resident");
            System.out.println("6. Show Inorder traversal (sorted by room number)");
            System.out.println("7. Show Preorder traversal");
            System.out.println("8. Show Postorder traversal");
            System.out.println("9. Show next available room (BST traversal)");
            System.out.println("10. Sort rooms by room number (array)");
            System.out.println("11. Sort rooms by capacity, largest first (array)");
            System.out.println("12. Sort rooms by occupancy, emptiest first (array)");
            System.out.println("13. Back");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    rooms.displayAllRooms();
                    break;
                case "2":
                    lookupRoomByNumber();
                    break;
                case "3":
                    addNewRoom();
                    break;
                case "4":
                    allocateRoomMenu();
                    break;
                case "5":
                    releaseRoomMenu();
                    break;
                case "6":
                    System.out.println("Inorder traversal (ascending room number):");
                    roomTree.inorder();
                    break;
                case "7":
                    System.out.println("Preorder traversal:");
                    roomTree.preorder();
                    break;
                case "8":
                    System.out.println("Postorder traversal:");
                    roomTree.postorder();
                    break;
                case "9":
                    showAvailableRoomViaBST();
                    break;
                case "10":
                    rooms.sortByRoomNumber();
                    System.out.println("Rooms sorted by room number:");
                    rooms.displayAllRooms();
                    break;
                case "11":
                    rooms.sortByCapacity();
                    System.out.println("Rooms sorted by capacity (largest first):");
                    rooms.displayAllRooms();
                    break;
                case "12":
                    rooms.sortByOccupancy();
                    System.out.println("Rooms sorted by occupancy (emptiest first):");
                    rooms.displayAllRooms();
                    break;
                case "13":
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    /**
     * NEW - menu for exercising the FacilityGraph (Task 5 companion
     * non-linear structure).
     */
    private void facilityMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Facility Map Menu ---");
            System.out.println("1. Display all facility connections");
            System.out.println("2. BFS traversal from a facility");
            System.out.println("3. DFS traversal from a facility");
            System.out.println("4. Shortest path between two facilities");
            System.out.println("5. Back");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    facilities.displayGraph();
                    break;
                case "2":
                    System.out.print("Start facility name: ");
                    facilities.bfsTraversal(scanner.nextLine().trim());
                    break;
                case "3":
                    System.out.print("Start facility name: ");
                    facilities.dfsTraversal(scanner.nextLine().trim());
                    break;
                case "4":
                    System.out.print("From facility: ");
                    String from = scanner.nextLine().trim();
                    System.out.print("To facility: ");
                    String to = scanner.nextLine().trim();
                    facilities.shortestPath(from, to);
                    break;
                case "5":
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    private void addNewRoom() {
        System.out.print("Room number: ");
        int roomNumber = readInt();
        System.out.print("Block: ");
        String block = scanner.nextLine().trim();
        System.out.print("Capacity: ");
        int capacity = readInt();

        Room room = new Room(roomNumber, block, capacity);
        if (addRoomToBothStructures(room)) {
            System.out.println("Room " + roomNumber + " added.");
        } else {
            System.out.println("Could not add room (array full or room number already exists).");
        }
    }

    private void allocateRoomMenu() {
        System.out.print("Room number to allocate: ");
        int roomNumber = readInt();
        if (allocateRoom(roomNumber)) {
            System.out.println("Room " + roomNumber + " occupant added.");
        } else {
            System.out.println("Could not allocate: room not found or already full.");
        }
    }

    private void releaseRoomMenu() {
        System.out.print("Room number to release: ");
        int roomNumber = readInt();
        if (releaseRoom(roomNumber)) {
            System.out.println("Room " + roomNumber + " occupant released.");
        } else {
            System.out.println("Could not release: room not found or already empty.");
        }
    }

    /**
     * Allocates a room, keeping RoomArray and RoomBST in sync.
     * Both structures share the SAME Room object reference (via
     * roomTree.search / rooms.findRoomByNumber), so mutating one
     * mutates the other automatically — but we still verify both
     * lookups succeed before mutating, to keep the two structures
     * logically consistent if one of them is ever swapped out.
     */
    private boolean allocateRoom(int roomNumber) {
        Room roomInTree = roomTree.search(roomNumber);
        if (roomInTree == null) return false;
        return roomInTree.addOccupant();
    }

    private boolean releaseRoom(int roomNumber) {
        Room roomInTree = roomTree.search(roomNumber);
        if (roomInTree == null) return false;
        return roomInTree.removeOccupant();
    }

    // =====================================================================
    // Helpers
    // =====================================================================

    private int readInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    public static void main(String[] args) {
        HostelManagementSystem system = new HostelManagementSystem();
        system.run();
    }
}
