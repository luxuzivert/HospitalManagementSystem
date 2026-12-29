public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0.0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);

        if (isValidText(specialization)) {
            this.specialization = specialization;
        } else {
            this.specialization = "Not assigned";
        }

        if (isValidSalary(salary)) {
            this.salary = salary;
        } else {
            this.salary = 0.0;
        }
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) {
            return false;
        }
        this.specialization = specialization;
        return true;
    }

    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    private boolean isValidText(String text) {
        if (text == null || text.isBlank()) {
            return false;
        }
        return true;
    }

    private boolean isValidSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            return false;
        }
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Doctor | ID: " + id + ", Name: " + getName() + ", Age: " + getAge()
                + ", Specialization: " + specialization + ", Salary: " + salary;
    }
}