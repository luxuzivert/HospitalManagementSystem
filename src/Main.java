import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Create 4 patients (both parameterized and no-arg constructors)
        Patient p1 = new Patient("Aruzhan Serik", 24, "Flu", 5000.0);
        Patient p2 = new Patient("Timur Alimov", 38, "Sprained Ankle", 12000.0);
        Patient p3 = new Patient("Dias Nurbek", 31, "Asthma", 8000.0);
        Patient p4 = new Patient();
        p4.setName("Dana Kassymova");
        p4.setAge(19);
        p4.setDiagnosis("Migraine");
        p4.addCharge(3500.0);

        // 2. Create 4 doctors (both parameterized and no-arg constructors)
        Doctor d1 = new Doctor("Dr. Arman Nurlan", 45, "Cardiology", 450000.0);
        Doctor d2 = new Doctor("Dr. Elena Kim", 34, "Neurology", 420000.0);
        Doctor d3 = new Doctor("Dr. Madina Sadykova", 41, "Pulmonology", 435000.0);
        Doctor d4 = new Doctor();
        d4.setName("Dr. Murat Bekov");
        d4.setAge(50);
        d4.setSpecialization("Orthopedics");
        d4.setSalary(480000.0);

        // 3. Store objects in arrays
        Patient[] patients = {p1, p2, p3, p4};
        Doctor[] doctors = {d1, d2, d3, d4};
        Person[] people = {p1, p2, p3, p4, d1, d2, d3, d4};

        // 4. Create 3 departments (Aggregation: reusing existing Doctor references)
        Department dep1 = new Department("Internal Medicine", new Doctor[]{d1, d3});
        Department dep2 = new Department("Neurology Center", new Doctor[]{d2});
        Department dep3 = new Department("Surgery & Orthopedics", new Doctor[]{d1, d4});
        Department[] departments = {dep1, dep2, dep3};

        // 5. Create 4 appointments (Association + Composition: reusing existing Patient & Doctor references)
        Appointment a1 = new Appointment(p1, d1, "2026-12-30", "10:00", "Room 101");
        Appointment a2 = new Appointment(p2, d4, "2026-12-30", "11:30", "Room 204");
        Appointment a3 = new Appointment(p3, d3, "2026-12-31", "13:00", "Room 108");
        Appointment a4 = new Appointment(p4, d2, "2026-12-31", "14:30", "Room 305");
        Appointment[] appointments = {a1, a2, a3, a4};

        // 6. Polymorphism demo using Person[]
        System.out.println("=== ALL PEOPLE (POLYMORPHISM DEMO) ===");
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
        }

        // 7. Demonstrate shared reference: updating a doctor updates the appointment
        System.out.println("\n=== SHARED REFERENCE DEMO (DOCTOR UPDATE) ===");
        System.out.println("Before updating Dr. Arman Nurlan:");
        a1.displayInfo();

        d1.setSpecialization("Interventional Cardiology");

        System.out.println("After updating Dr. Arman Nurlan:");
        a1.displayInfo();

        // 8. Console Menu
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1 - Display all patients");
            System.out.println("2 - Display all doctors");
            System.out.println("3 - Display departments and their doctors");
            System.out.println("4 - Display appointments and their details");
            System.out.println("5 - Find a person by ID");
            System.out.println("6 - Add a patient charge");
            System.out.println("7 - Pay a patient bill");
            System.out.println("8 - Update a doctor's specialization");
            System.out.println("0 - Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a number from 0 to 8.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    for (int i = 0; i < patients.length; i++) {
                        patients[i].displayInfo();
                    }
                    break;

                case 2:
                    for (int i = 0; i < doctors.length; i++) {
                        doctors[i].displayInfo();
                    }
                    break;

                case 3:
                    for (int i = 0; i < departments.length; i++) {
                        departments[i].displayInfo();
                    }
                    break;

                case 4:
                    for (int i = 0; i < appointments.length; i++) {
                        appointments[i].displayInfo();
                    }
                    break;

                case 5:
                    System.out.print("Enter person ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Error: Invalid ID.");
                        scanner.nextLine();
                        break;
                    }
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    boolean found = false;
                    for (int i = 0; i < people.length; i++) {
                        if (people[i].getId() == searchId) {
                            people[i].displayInfo();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Error: Person with ID " + searchId + " not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter patient ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Error: Invalid ID.");
                        scanner.nextLine();
                        break;
                    }
                    int chargeId = scanner.nextInt();
                    scanner.nextLine();

                    Patient chargePatient = null;
                    for (int i = 0; i < patients.length; i++) {
                        if (patients[i].getId() == chargeId) {
                            chargePatient = patients[i];
                            break;
                        }
                    }
                    if (chargePatient == null) {
                        System.out.println("Error: Patient not found.");
                        break;
                    }

                    System.out.print("Enter charge amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Error: Invalid number.");
                        scanner.nextLine();
                        break;
                    }
                    double chargeAmount = scanner.nextDouble();
                    scanner.nextLine();

                    if (chargePatient.addCharge(chargeAmount)) {
                        System.out.println("Success! New balance: " + chargePatient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Invalid charge amount. Balance unchanged.");
                    }
                    break;

                case 7:
                    System.out.print("Enter patient ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Error: Invalid ID.");
                        scanner.nextLine();
                        break;
                    }
                    int payId = scanner.nextInt();
                    scanner.nextLine();

                    Patient payPatient = null;
                    for (int i = 0; i < patients.length; i++) {
                        if (patients[i].getId() == payId) {
                            payPatient = patients[i];
                            break;
                        }
                    }
                    if (payPatient == null) {
                        System.out.println("Error: Patient not found.");
                        break;
                    }

                    System.out.print("Enter payment amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Error: Invalid number.");
                        scanner.nextLine();
                        break;
                    }
                    double payAmount = scanner.nextDouble();
                    scanner.nextLine();

                    if (payPatient.payBill(payAmount)) {
                        System.out.println("Success! Remaining balance: " + payPatient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Payment rejected. Balance unchanged.");
                    }
                    break;

                case 8:
                    System.out.print("Enter doctor ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Error: Invalid ID.");
                        scanner.nextLine();
                        break;
                    }
                    int docId = scanner.nextInt();
                    scanner.nextLine();

                    Doctor doc = null;
                    for (int i = 0; i < doctors.length; i++) {
                        if (doctors[i].getId() == docId) {
                            doc = doctors[i];
                            break;
                        }
                    }
                    if (doc == null) {
                        System.out.println("Error: Doctor not found.");
                        break;
                    }

                    System.out.print("Enter new specialization: ");
                    String newSpec = scanner.nextLine();

                    if (doc.setSpecialization(newSpec)) {
                        System.out.println("Success! Updated specialization to: " + doc.getSpecialization());
                    } else {
                        System.out.println("Error: Invalid specialization. Value unchanged.");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Error: Please choose a number from 0 to 8.");
            }
        }

        scanner.close();
    }
}