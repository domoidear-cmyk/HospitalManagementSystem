public class Person {
    protected final int id;
    private String name;
    private int age;
    private static int idGenerator = 1;
    public Person() { this("Unknown", 0); }
    public Person(String name, int age) {
        id = idGenerator++;
        this.name = validName(name) ? name.trim() : "Unknown";
        this.age = validAge(age) ? age : 0;
    }
    private boolean validName(String value) { return value != null && !value.isBlank(); }
    private boolean validAge(int value) { return value >= 0 && value <= 120; }
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean setName(String value) { if (!validName(value)) return false; name = value.trim(); return true; }
    public boolean setAge(int value) { if (!validAge(value)) return false; age = value; return true; }
    String identityLabel() { return "Person #" + id + " — " + name; }
    public void displayInfo() { System.out.println(toString()); }
    @Override public String toString() { return "Person{id=" + id + ", name='" + name + "', age=" + age + "}"; }
}
