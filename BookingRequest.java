
public class BookingRequest {
    private int bookingId;
    private String residentId;
    private String residentName;
    private long timestamp;

    public BookingRequest(int bookingId, String residentId, String residentName) {
        this.bookingId = bookingId;
        this.residentId = residentId;
        this.residentName = residentName;
        this.timestamp = System.currentTimeMillis();
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getResidentId() {
        return residentId;
    }

    public String getResidentName() {
        return residentName;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Booking #" + bookingId + " - " + residentName + " ('" + residentId + "') [" + timestamp + "]";
    }
}
