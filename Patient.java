public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;
    public Patient() { this("Unknown", 0, "Not assigned", 0); }
    public Patient(String name, int age) { this(name, age, "Not assigned", 0); }
    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);
        this.diagnosis = validDiagnosis(diagnosis) ? diagnosis.trim() : "Not assigned";
        outstandingBalance = validMoney(balance) ? balance : 0;
    }
    private boolean validDiagnosis(String v) { return v != null && !v.isBlank(); }
    private boolean validMoney(double v) { return Double.isFinite(v) && v >= 0; }
    public String getDiagnosis() { return diagnosis; }
    public double getOutstandingBalance() { return outstandingBalance; }
    public boolean setDiagnosis(String v) { if (!validDiagnosis(v)) return false; diagnosis = v.trim(); return true; }
    boolean setOutstandingBalance(double v) { if (!validMoney(v)) return false; outstandingBalance = v; return true; }
    @Override public boolean addCharge(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || !Double.isFinite(outstandingBalance + amount)) return false;
        outstandingBalance += amount; return true;
    }
    @Override public boolean payBill(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || amount > outstandingBalance) return false;
        outstandingBalance -= amount; return true;
    }
    @Override public void displayInfo() { System.out.println(toString()); }
    @Override public String toString() { return "Patient{id=" + id + ", name='" + getName() + "', age=" + getAge() + ", diagnosis='" + diagnosis + "', outstandingBalance=" + String.format("%.2f", outstandingBalance) + "}"; }
}
