
public class Room {
    private int roomNumber;
    private String block;
    private int capacity;
    private int occupantsCount;

    public Room(int roomNumber, String block, int capacity) {
        this.roomNumber = roomNumber;
        this.block = block;
        this.capacity = capacity;
        this.occupantsCount = 0;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getBlock() {
        return block;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupantsCount() {
        return occupantsCount;
    }

    public boolean isAvailable() {
        return occupantsCount < capacity;
    }


    public boolean addOccupant() {
        if (isAvailable()) {
            occupantsCount++;
            return true;
        }
        return false;
    }

    public boolean removeOccupant() {
        if (occupantsCount > 0) {
            occupantsCount--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String status = isAvailable() ? "Available" : "Full";
        return "Room " + roomNumber + " [Block " + block + ", " +
               occupantsCount + "/" + capacity + " occupied, " + status + "]";
    }
}
