public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (isValidText(name)) {
            this.name = name;
        } else {
            this.name = "Unknown Department";
        }

        if (doctors != null) {
            this.doctors = doctors;
        } else {
            this.doctors = new Doctor[0];
        }
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }

    public boolean setName(String name) {
        if (!isValidText(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    private boolean isValidText(String text) {
        if (text == null || text.isBlank()) {
            return false;
        }
        return true;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i] != null) {
                System.out.println("  - " + doctors[i]);
            }
        }
    }

    @Override
    public String toString() {
        return "Department: " + name + " (" + doctors.length + " doctors)";
    }
}