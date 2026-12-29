import java.util.Scanner;

/** Console entry point and sample data for HospitalManagementSystem. */
public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final Patient[] PATIENTS = new Patient[3];
    private static final Doctor[] DOCTORS = new Doctor[3];
    private static final Department[] DEPARTMENTS = new Department[2];
    private static final Appointment[] APPOINTMENTS = new Appointment[3];

    public static void main(String[] args) {
        seedData();
        Person[] people = { PATIENTS[0], DOCTORS[0], PATIENTS[1], DOCTORS[1], PATIENTS[2], DOCTORS[2] };
        System.out.println("Hospital Management System — OOP demonstration");
        System.out.println("Person is the direct superclass of Patient and Doctor; Object is their indirect superclass.");
        System.out.println("Person array demonstrates runtime overriding:");
        for (Person person : people) person.displayInfo();
        System.out.println("Package-private helper example: " + PATIENTS[0].identityLabel());
        demonstrateBilling();
        runMenu();
    }

    private static void seedData() {
        PATIENTS[0] = new Patient("Amina Yusuf", 34, "Recovering", 5000);
        PATIENTS[1] = new Patient();
        PATIENTS[1].setName("Daniel Okafor"); PATIENTS[1].setAge(51); PATIENTS[1].setDiagnosis("Hypertension");
        PATIENTS[2] = new Patient("Maya Chen", 27, "Routine follow-up", 0);
        DOCTORS[0] = new Doctor("Leila Hassan", 42, "Cardiology", 145000);
        DOCTORS[1] = new Doctor();
        DOCTORS[1].setName("Noah Mensah"); DOCTORS[1].setAge(38); DOCTORS[1].setSpecialization("Pediatrics"); DOCTORS[1].setSalary(128000);
        DOCTORS[2] = new Doctor("Sofia Patel", 46, "Neurology", 152000);
        DEPARTMENTS[0] = new Department("Heart & Vascular", new Doctor[]{DOCTORS[0]});
        DEPARTMENTS[1] = new Department("Specialty Care", new Doctor[]{DOCTORS[1], DOCTORS[2]});
        APPOINTMENTS[0] = new Appointment(PATIENTS[0], DOCTORS[0], "2026-10-12", "09:30", "Room 204");
        APPOINTMENTS[1] = new Appointment(PATIENTS[1], DOCTORS[1], "2026-10-12", "11:00", "Room 108");
        APPOINTMENTS[2] = new Appointment(PATIENTS[2], DOCTORS[2], "2026-10-13", "14:15", "Room 312");
        DOCTORS[0].setSpecialization("Interventional Cardiology");
        System.out.println("Sample check: updated specialty appears through appointment reference:");
        APPOINTMENTS[0].displayInfo();
    }

    private static void demonstrateBilling() {
        System.out.println("Billing demonstration: " + PATIENTS[0].getOutstandingBalance());
        System.out.println("Charge 2000: " + PATIENTS[0].addCharge(2000) + " (balance " + PATIENTS[0].getOutstandingBalance() + ")");
        System.out.println("Pay 3000: " + PATIENTS[0].payBill(3000) + " (balance " + PATIENTS[0].getOutstandingBalance() + ")");
        System.out.println("Pay 5000: " + PATIENTS[0].payBill(5000) + " (balance " + PATIENTS[0].getOutstandingBalance() + ")");
    }

    private static void runMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n1 Display patients | 2 Display doctors | 3 Departments and doctors | 4 Appointments");
            System.out.println("5 Find person by ID | 6 Add patient charge | 7 Pay patient bill | 8 Update doctor specialization | 0 Exit");
            System.out.print("Choice: ");
            if (!INPUT.hasNextInt()) { INPUT.nextLine(); System.out.println("Error: enter a menu number."); continue; }
            int choice = INPUT.nextInt(); INPUT.nextLine();
            switch (choice) {
                case 1 -> { for (Patient p : PATIENTS) p.displayInfo(); }
                case 2 -> { for (Doctor d : DOCTORS) d.displayInfo(); }
                case 3 -> { for (Department d : DEPARTMENTS) d.displayInfo(); }
                case 4 -> { for (Appointment a : APPOINTMENTS) a.displayInfo(); }
                case 5 -> findPerson();
                case 6 -> billing(true);
                case 7 -> billing(false);
                case 8 -> updateDoctor();
                case 0 -> { System.out.println("Goodbye."); running = false; }
                default -> System.out.println("Error: choose a number from 0 to 8.");
            }
        }
    }

    private static void findPerson() {
        Integer id = readInt("Person ID: "); if (id == null) return;
        for (Patient p : PATIENTS) if (p.getId() == id) { p.displayInfo(); return; }
        for (Doctor d : DOCTORS) if (d.getId() == id) { d.displayInfo(); return; }
        System.out.println("Error: no person found with ID " + id + ".");
    }
    private static void billing(boolean charge) {
        Integer id = readInt("Patient ID: "); if (id == null) return;
        Patient patient = findPatient(id);
        if (patient == null) { System.out.println("Error: no patient found with ID " + id + "."); return; }
        Double amount = readDouble("Amount: "); if (amount == null) return;
        boolean success = charge ? patient.addCharge(amount) : patient.payBill(amount);
        System.out.println(success ? "Success. New balance: " + String.format("%.2f", patient.getOutstandingBalance())
                : "Error: invalid amount or payment exceeds the outstanding balance.");
    }
    private static Patient findPatient(int id) {
        for (Patient p : PATIENTS) if (p.getId() == id) return p;
        return null;
    }
    private static void updateDoctor() {
        Integer id = readInt("Doctor ID: "); if (id == null) return;
        Doctor doctor = null;
        for (Doctor d : DOCTORS) if (d.getId() == id) doctor = d;
        if (doctor == null) { System.out.println("Error: no doctor found with ID " + id + "."); return; }
        System.out.print("New specialization: "); String value = INPUT.nextLine();
        if (doctor.setSpecialization(value)) System.out.println("Success. " + doctor.staffBadge());
        else System.out.println("Error: specialization cannot be blank.");
    }
    private static Integer readInt(String prompt) {
        System.out.print(prompt);
        if (!INPUT.hasNextInt()) { INPUT.nextLine(); System.out.println("Error: enter a whole number."); return null; }
        int result = INPUT.nextInt(); INPUT.nextLine(); return result;
    }
    private static Double readDouble(String prompt) {
        System.out.print(prompt);
        if (!INPUT.hasNextDouble()) { INPUT.nextLine(); System.out.println("Error: enter a numeric amount."); return null; }
        double result = INPUT.nextDouble(); INPUT.nextLine(); return result;
    }
}
