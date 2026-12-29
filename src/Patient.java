public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);

        if (isValidText(diagnosis)) {
            this.diagnosis = diagnosis;
        } else {
            this.diagnosis = "Not assigned";
        }

        if (isValidNonNegative(outstandingBalance)) {
            this.outstandingBalance = outstandingBalance;
        } else {
            this.outstandingBalance = 0.0;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    // Validated setter for diagnosis (NO public setter for outstandingBalance!)
    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis;
        return true;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidPositive(amount)) {
            return false;
        }
        double newBalance = outstandingBalance + amount;
        if (!Double.isFinite(newBalance)) {
            return false;
        }
        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidPositive(amount)) {
            return false;
        }
        if (amount > outstandingBalance) {
            return false;
        }
        outstandingBalance = outstandingBalance - amount;
        return true;
    }

    // Private validation helpers
    private boolean isValidText(String text) {
        if (text == null || text.isBlank()) {
            return false;
        }
        return true;
    }

    private boolean isValidNonNegative(double amount) {
        if (!Double.isFinite(amount) || amount < 0) {
            return false;
        }
        return true;
    }

    private boolean isValidPositive(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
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
        // Uses protected 'id' directly, and private fields via getters
        return "Patient | ID: " + id + ", Name: " + getName() + ", Age: " + getAge()
                + ", Diagnosis: " + diagnosis + ", Balance: " + outstandingBalance;
    }
}