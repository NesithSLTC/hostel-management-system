
public class Resident {
    private String residentId;
    private String name;
    private String contact;
    private int roomNumber;
    private String checkOutDate;

    public Resident(String residentId, String name, String contact, String checkOutDate) {
        this.residentId = residentId;
        this.name = name;
        this.contact = contact;
        this.checkOutDate = checkOutDate;
        this.roomNumber = -1;
    }

    public String getResidentId() {
        return residentId;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public boolean hasRoom() {
        return roomNumber != -1;
    }

    @Override
    public String toString() {
        String roomInfo = hasRoom() ? ("Room " + roomNumber) : "No room assigned";
        return "Resident{id='" + residentId + "', name='" + name + "', contact='" + contact +
               "', checkOut='" + checkOutDate + "', " + roomInfo + "}";
    }
}
