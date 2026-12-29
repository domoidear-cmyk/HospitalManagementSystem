/** Appointment associates existing people and composes its own immutable details value. */
public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;
    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        if (patient == null || doctor == null) throw new IllegalArgumentException("Patient and doctor are required.");
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public AppointmentDetails getDetails() { return details; }
    public void displayInfo() { System.out.println("Appointment: " + details + "\n  " + patient + "\n  " + doctor); }
}
