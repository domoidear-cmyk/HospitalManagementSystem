public class Doctor extends Person {
    private String specialization;
    private double salary;
    public Doctor() { this("Unknown", 0, "Not assigned", 0); }
    public Doctor(String name, int age) { this(name, age, "Not assigned", 0); }
    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = validSpecialization(specialization) ? specialization.trim() : "Not assigned";
        this.salary = validMoney(salary) ? salary : 0;
    }
    private boolean validSpecialization(String v) { return v != null && !v.isBlank(); }
    private boolean validMoney(double v) { return Double.isFinite(v) && v >= 0; }
    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }
    public boolean setSpecialization(String v) { if (!validSpecialization(v)) return false; specialization = v.trim(); return true; }
    public boolean setSalary(double v) { if (!validMoney(v)) return false; salary = v; return true; }
    public String staffBadge() { return "Doctor #" + id + " — " + getName() + " (" + specialization + ")"; }
    @Override public void displayInfo() { System.out.println(toString()); }
    @Override public String toString() { return "Doctor{id=" + id + ", name='" + getName() + "', age=" + getAge() + ", specialization='" + specialization + "', salary=" + String.format("%.2f", salary) + "}"; }
}
