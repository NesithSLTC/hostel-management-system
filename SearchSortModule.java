class RoomCategory {
    String hub;
    String sharingType;
    double monthlyPrice;

    public RoomCategory(String hub, String sharingType, double monthlyPrice) {
        this.hub = hub;
        this.sharingType = sharingType;
        this.monthlyPrice = monthlyPrice;
    }

    @Override
    public String toString() {
        return hub + " | " + sharingType + " | Rs. " + String.format("%,.2f", monthlyPrice) + " / month";
    }
}

class StudentNode {
    int studentId;
    String name;
    String studentMail;
    String homeAddress;
    String phoneNumber;
    int roomNumber;
    RoomCategory category;
    StudentNode next;

    public StudentNode(int studentId, String name, String studentMail, String homeAddress,
                       String phoneNumber, int roomNumber, RoomCategory category) {
        this.studentId = studentId;
        this.name = name;
        this.studentMail = studentMail;
        this.homeAddress = homeAddress;
        this.phoneNumber = phoneNumber;
        this.roomNumber = roomNumber;
        this.category = category;
        this.next = null;
    }
}

class CustomStudentLinkedList {
    private StudentNode head;
    private int size;

    public CustomStudentLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void addResident(int studentId, String name, String studentMail, String homeAddress,
                            String phoneNumber, int roomNumber, RoomCategory category) {
        StudentNode newNode = new StudentNode(studentId, name, studentMail, homeAddress,
                phoneNumber, roomNumber, category);

        if (head == null) {
            head = newNode;
        } else {
            StudentNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        size++;
    }

    public StudentNode getHead() {
        return head;
    }

    public int getSize() {
        return size;
    }

    public void displayAllResidents() {
        System.out.println("\n===== ALL RESIDENTS (" + size + ") =====");
        if (head == null) {
            System.out.println("No residents registered yet.");
            return;
        }

        StudentNode temp = head;
        int count = 1;
        while (temp != null) {
            System.out.println("\n--- Resident #" + count + " ---");
            printStudent(temp);
            temp = temp.next;
            count++;
        }
    }

    private void printStudent(StudentNode s) {
        System.out.println("Student ID   : " + s.studentId);
        System.out.println("Name         : " + s.name);
        System.out.println("Email        : " + s.studentMail);
        System.out.println("Home Address : " + s.homeAddress);
        System.out.println("Phone Number : " + s.phoneNumber);
        System.out.println("Room Number  : " + s.roomNumber);
        System.out.println("Room Category: " + s.category);
    }

    public void printResident(StudentNode s) {
        printStudent(s);
    }

    public void setHead(StudentNode newHead) {
        this.head = newHead;
    }

    public void rebuildSize() {
        int count = 0;
        StudentNode temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        size = count;
    }

    public StudentNode searchStudentById(int searchId) {
        StudentNode temp = head;
        while (temp != null) {
            if (temp.studentId == searchId) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    public StudentNode searchStudentByName(String targetName) {
        StudentNode temp = head;
        while (temp != null) {
            if (temp.name != null && temp.name.equalsIgnoreCase(targetName)) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    public void bubbleSortByName() {
        if (head == null || head.next == null) return;

        boolean swapped;
        do {
            swapped = false;
            StudentNode current = head;

            while (current.next != null) {
                if (current.name.compareToIgnoreCase(current.next.name) > 0) {
                    swapStudentData(current, current.next);
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void selectionSortByStudentId() {
        if (head == null || head.next == null) return;

        StudentNode current = head;
        while (current != null) {
            StudentNode min = current;
            StudentNode next = current.next;

            while (next != null) {
                if (next.studentId < min.studentId) {
                    min = next;
                }
                next = next.next;
            }

            if (min != current) {
                swapStudentData(current, min);
            }
            current = current.next;
        }
    }

    public void insertionSortByRoomNumber() {
        if (head == null || head.next == null) return;

        StudentNode sorted = null;
        StudentNode current = head;

        while (current != null) {
            StudentNode next = current.next;
            sorted = sortedInsertByRoomNumber(sorted, current);
            current = next;
        }

        head = sorted;
    }

    private StudentNode sortedInsertByRoomNumber(StudentNode sorted, StudentNode node) {
        if (sorted == null || node.roomNumber < sorted.roomNumber) {
            node.next = sorted;
            return node;
        }

        StudentNode current = sorted;
        while (current.next != null && current.next.roomNumber <= node.roomNumber) {
            current = current.next;
        }

        node.next = current.next;
        current.next = node;
        return sorted;
    }

    private void swapStudentData(StudentNode a, StudentNode b) {
        int tempId = a.studentId;
        a.studentId = b.studentId;
        b.studentId = tempId;

        String tempName = a.name;
        a.name = b.name;
        b.name = tempName;

        String tempMail = a.studentMail;
        a.studentMail = b.studentMail;
        b.studentMail = tempMail;

        String tempAddress = a.homeAddress;
        a.homeAddress = b.homeAddress;
        b.homeAddress = tempAddress;

        String tempPhone = a.phoneNumber;
        a.phoneNumber = b.phoneNumber;
        b.phoneNumber = tempPhone;

        int tempRoom = a.roomNumber;
        a.roomNumber = b.roomNumber;
        b.roomNumber = tempRoom;

        RoomCategory tempCategory = a.category;
        a.category = b.category;
        b.category = tempCategory;
    }
}

public class SearchSortModule {

    public RoomCategory linearSearchRoomCategoryByHub(RoomCategory[] categories, String hub) {
        for (int i = 0; i < categories.length; i++) {
            if (categories[i] != null && categories[i].hub.equalsIgnoreCase(hub)) {
                return categories[i];
            }
        }
        return null;
    }

    public RoomCategory linearSearchRoomCategoryByPrice(RoomCategory[] categories, double price) {
        for (int i = 0; i < categories.length; i++) {
            if (categories[i] != null && categories[i].monthlyPrice == price) {
                return categories[i];
            }
        }
        return null;
    }

    public StudentNode linearSearchResidentById(CustomStudentLinkedList residents, int studentId) {
        return residents.searchStudentById(studentId);
    }

    public StudentNode linearSearchResidentByName(CustomStudentLinkedList residents, String name) {
        return residents.searchStudentByName(name);
    }

    public void displayResidents(CustomStudentLinkedList residents) {
        residents.displayAllResidents();
    }

    public void bubbleSortResidentsByName(CustomStudentLinkedList residents) {
        residents.bubbleSortByName();
    }

    public void selectionSortResidentsByStudentId(CustomStudentLinkedList residents) {
        residents.selectionSortByStudentId();
    }

    public void insertionSortResidentsByRoomNumber(CustomStudentLinkedList residents) {
        residents.insertionSortByRoomNumber();
    }

    public void mergeSortRoomCategoriesByPrice(RoomCategory[] categories) {
        if (categories == null || categories.length < 2) return;
        mergeSort(categories, 0, categories.length - 1);
    }

    private void mergeSort(RoomCategory[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private void merge(RoomCategory[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        RoomCategory[] leftArr = new RoomCategory[n1];
        RoomCategory[] rightArr = new RoomCategory[n2];

        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i].monthlyPrice <= rightArr[j].monthlyPrice) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    public void quickSortRoomCategoriesByPrice(RoomCategory[] categories) {
        if (categories == null || categories.length < 2) return;
        quickSort(categories, 0, categories.length - 1);
    }

    private void quickSort(RoomCategory[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(RoomCategory[] arr, int low, int high) {
        RoomCategory pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].monthlyPrice <= pivot.monthlyPrice) {
                i++;
                RoomCategory temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        RoomCategory temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public void displayRoomCategories(RoomCategory[] categories) {
        System.out.println("\n===== ROOM CATEGORIES =====");
        for (int i = 0; i < categories.length; i++) {
            if (categories[i] != null) {
                System.out.println((i + 1) + ". " + categories[i]);
            }
        }
    }

    public static void main(String[] args) {
        RoomCategory[] roomCategories = new RoomCategory[5];
        roomCategories[0] = new RoomCategory("Hub 1", "2-Sharing (Fan)", 9000);
        roomCategories[1] = new RoomCategory("Hub 2", "2-Sharing (Fan)", 15000);
        roomCategories[2] = new RoomCategory("Hub 1", "4-Sharing (Fan)", 7500);
        roomCategories[3] = new RoomCategory("Hub 2", "4-Sharing (Fan)", 9500);
        roomCategories[4] = new RoomCategory("Hub 2", "6-Sharing (Fan)", 8000);

        CustomStudentLinkedList residentList = new CustomStudentLinkedList();

        residentList.addResident(
                101, "Nimal Perera", "nimal.p@campus.edu.lk",
                "No. 12, Galle Road, Colombo", "0771234567",
                204, roomCategories[0]
        );

        residentList.addResident(
                102, "Kavindi Silva", "kavindi.s@campus.edu.lk",
                "No. 45, Kandy Road, Kurunegala", "0719876543",
                310, roomCategories[3]
        );

        residentList.addResident(
                103, "Ashan Fernando", "ashan.f@campus.edu.lk",
                "No. 8, Negombo Road, Gampaha", "0752345678",
                118, roomCategories[4]
        );

        SearchSortModule module = new SearchSortModule();

        module.displayRoomCategories(roomCategories);

        System.out.println("\n===== LINEAR SEARCH: RESIDENT BY ID =====");
        StudentNode found = module.linearSearchResidentById(residentList, 102);
        if (found != null) {
            residentList.printResident(found);
        } else {
            System.out.println("Resident not found.");
        }

        System.out.println("\n===== BUBBLE SORT: RESIDENTS BY NAME =====");
        module.bubbleSortResidentsByName(residentList);
        residentList.displayAllResidents();

        System.out.println("\n===== SELECTION SORT: RESIDENTS BY STUDENT ID =====");
        module.selectionSortResidentsByStudentId(residentList);
        residentList.displayAllResidents();

        System.out.println("\n===== INSERTION SORT: RESIDENTS BY ROOM NUMBER =====");
        module.insertionSortResidentsByRoomNumber(residentList);
        residentList.displayAllResidents();

        System.out.println("\n===== MERGE SORT: ROOM CATEGORIES BY PRICE =====");
        module.mergeSortRoomCategoriesByPrice(roomCategories);
        module.displayRoomCategories(roomCategories);

        System.out.println("\n===== QUICK SORT: ROOM CATEGORIES BY PRICE =====");
        module.quickSortRoomCategoriesByPrice(roomCategories);
        module.displayRoomCategories(roomCategories);
    }
}
