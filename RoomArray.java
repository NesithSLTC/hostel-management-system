public class RoomArray {
    private Room[] rooms;
    private int count;

    public RoomArray(int capacity) { rooms = new Room[capacity]; count = 0; }

    public boolean addRoom(Room room) {
        if (count >= rooms.length) return false;
        rooms[count++] = room;
        return true;
    }

    public Room findRoomByNumber(int roomNumber) {
        for (int i = 0; i < count; i++) {
            if (rooms[i].getRoomNumber() == roomNumber) return rooms[i];
        }
        return null;
    }

    public Room findAvailableRoom() {
        for (int i = 0; i < count; i++) {
            if (rooms[i].isAvailable()) return rooms[i];
        }
        return null;
    }

    public boolean allocateRoom(int roomNumber) {
        Room room = findRoomByNumber(roomNumber);
        return room != null && room.addOccupant();
    }

    public boolean releaseRoom(int roomNumber) {
        Room room = findRoomByNumber(roomNumber);
        return room != null && room.removeOccupant();
    }

    public void displayAllRooms() {
        if (count == 0) { System.out.println("No rooms configured yet."); return; }
        for (int i = 0; i < count; i++) System.out.println(rooms[i]);
    }

    public Room getRoomAt(int index) { return rooms[index]; }
    public int size() { return count; }

    // ---------------------------------------------------------------
    // NEW: sorting methods (Task requirement - manual insertion sort,
    // no Collections.sort / Arrays.sort, so it still counts as your
    // own algorithm work for the report).
    // Each is O(n^2) worst case, O(n) best case (already-sorted input).
    // ---------------------------------------------------------------

    /** Sorts rooms ascending by room number, in place. */
    public void sortByRoomNumber() {
        for (int i = 1; i < count; i++) {
            Room key = rooms[i];
            int j = i - 1;
            while (j >= 0 && rooms[j].getRoomNumber() > key.getRoomNumber()) {
                rooms[j + 1] = rooms[j];
                j--;
            }
            rooms[j + 1] = key;
        }
    }

    /** Sorts rooms descending by capacity, in place (biggest rooms first). */
    public void sortByCapacity() {
        for (int i = 1; i < count; i++) {
            Room key = rooms[i];
            int j = i - 1;
            while (j >= 0 && rooms[j].getCapacity() < key.getCapacity()) {
                rooms[j + 1] = rooms[j];
                j--;
            }
            rooms[j + 1] = key;
        }
    }

    /** Sorts rooms ascending by current occupant count (emptiest rooms first). */
    public void sortByOccupancy() {
        for (int i = 1; i < count; i++) {
            Room key = rooms[i];
            int j = i - 1;
            while (j >= 0 && rooms[j].getOccupantsCount() > key.getOccupantsCount()) {
                rooms[j + 1] = rooms[j];
                j--;
            }
            rooms[j + 1] = key;
        }
    }
}
