public class Appointment {
    private Patient patient;                  // Association (existing object)
    private Doctor doctor;                    // Association (existing object)
    private final AppointmentDetails details; // Composition (created & owned here)

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayInfo() {
        System.out.println("Appointment | " + details);
        if (patient != null) {
            System.out.println("  Patient: " + patient.getShortInfo() + " (Diagnosis: " + patient.getDiagnosis() + ")");
        }
        if (doctor != null) {
            System.out.println("  Doctor:  " + doctor.getShortInfo() + " (Specialization: " + doctor.getSpecialization() + ")");
        }
    }

    @Override
    public String toString() {
        return "Appointment [" + details + "]";
    }
}