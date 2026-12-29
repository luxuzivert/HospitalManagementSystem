# Hospital Management System

## Overview
Java OOP console application modeling hospital entities (`Person`, `Patient`, `Doctor`, `Department`, `Appointment`, `AppointmentDetails`) and the `Billable` interface. Demonstrates encapsulation, data validation, inheritance, polymorphism, and UML relationships (aggregation, association, composition, and interface realization).

- **Direct & Indirect Superclasses:** `Person` is the direct superclass of `Patient` and `Doctor`. `java.lang.Object` is their indirect superclass, demonstrated by overriding `toString()`.
- **Access Modifiers:** `protected id` is accessed directly in subclasses; `private` fields are accessed via getters; `Person.getShortInfo()` is package-private and called by `Appointment`.

## How to Run
1. Open the project in IntelliJ IDEA (JDK 17+).
2. Run `src/Main.java`.
3. Use menu options `1`–`8` to interact with the system and `0` to exit.

## UML Diagram
Located in `docs/uml.png`.

![UML Class Diagram](docs/uml.png)

## Test Scenarios
| Test Scenario | Input | Expected Result | Actual Result |
| :--- | :--- | :--- | :--- |
| Create patient and doctor objects | 4 patients, 3 doctors created at startup | Unique IDs 1–7 across both subclasses | Passed (IDs 1–7 assigned sequentially) |
| Invalid name, age or salary | Blank name, age -5 or 150, negative salary | Safe constructor default or unchanged existing value | Passed (defaults used / setter returned false) |
| Charge 2000 to balance 5000 | Option 6 → ID `1`, amount `2000` | Balance becomes `7000.0` | Passed (`7000.0`) |
| Pay 3000 from balance 7000 | Option 7 → ID `1`, amount `3000` | Balance becomes `4000.0` | Passed (`4000.0`) |
| Pay 5000 from balance 4000 | Option 7 → ID `1`, amount `5000` | Rejected; balance unchanged (`4000.0`) | Passed (error shown, balance `4000.0`) |
| Zero, negative or nonfinite amount | Option 6/7 → `0`, `-100`, `NaN` | Rejected; balance unchanged | Passed (error shown, balance unchanged) |
| Update a doctor specialization | Option 8 → ID `5` → `Cardiac Surgery`, then Option 4 | Appointment displays `Cardiac Surgery` | Passed (updated value shown in Appointment) |
| Display department / appointment | Option 3 and Option 4 | Correct linked objects and owned details | Passed (all links & details displayed) |
| Unknown ID or invalid menu input | Menu `abc` or `99`; Option 5 → ID `99` | Error message; menu continues | Passed (no crash, menu repeats) |
| Select Exit | Menu `0` | Application terminates normally | Passed (exit code 0) |