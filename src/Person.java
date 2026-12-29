public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    // No-argument constructor
    public Person() {
        this.id = idGenerator++;
        this.name = "Unknown";
        this.age = 0;
    }

    // Parameterized constructor
    public Person(String name, int age) {
        this.id = idGenerator++;

        if (isValidName(name)) {
            this.name = name;
        } else {
            this.name = "Unknown";
        }

        if (isValidAge(age)) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }

    // Getters (no setter for id!)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Validated setters (keep old value if invalid)
    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setAge(int age) {
        if (!isValidAge(age)) {
            return false;
        }
        this.age = age;
        return true;
    }

    // Private validation helpers
    private boolean isValidName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        return true;
    }

    private boolean isValidAge(int age) {
        if (age < 0 || age > 120) {
            return false;
        }
        return true;
    }

    // Package-private helper (no public/private keyword) — called by Appointment
    String getShortInfo() {
        return "ID " + id + " - " + name;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Person | ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}