import java.time.LocalDate;
import java.time.LocalTime;

/** Immutable details value created and owned by an Appointment. */
public class AppointmentDetails {
    private final LocalDate date;
    private final LocalTime time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        try { this.date = LocalDate.parse(required(date, "date")); }
        catch (RuntimeException e) { throw new IllegalArgumentException("Date must use YYYY-MM-DD."); }
        try { this.time = LocalTime.parse(required(time, "time")); }
        catch (RuntimeException e) { throw new IllegalArgumentException("Time must use HH:MM."); }
        this.room = required(room, "room");
    }
    private static String required(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " cannot be blank.");
        return value.trim();
    }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public String getRoom() { return room; }
    @Override public String toString() { return "date=" + date + ", time=" + time + ", room='" + room + "'"; }
}
