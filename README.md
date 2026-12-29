# HospitalManagementSystem

A Java console application demonstrating encapsulation, validation, inheritance, overriding, an interface, and object relationships.

## Run

Open the project in IntelliJ IDEA and run `Main.java`. With a JDK installed, run from the project root:

```text
javac *.java
java Main
```

The startup demonstration creates three patients, three doctors, two departments and three appointments, exercises billing, and shows that a changed doctor specialization is visible through an existing appointment reference. The interactive menu runs until option `0` is selected.

## Design

- `Person` owns shared identity, name and age state. IDs are generated once across both subclasses.
- `Patient` extends `Person` and implements `Billable`; balance changes happen through validated charge and payment operations.
- `Doctor` extends `Person` and validates specialization and salary.
- `Department` aggregates existing `Doctor` objects in an array. It clones arrays on input and output while keeping doctor references.
- `Appointment` associates existing `Patient` and `Doctor` references and privately owns a final `AppointmentDetails` value object.
- `Main` contains sample setup and console input/output; validation and business rules live in domain classes.

See [UML class diagram (PDF)](docs/uml-class-diagram.pdf) and [scenario evidence](docs/test-evidence.md).

## Submission checklist

The project source, UML diagram and scenario evidence are included. To publish, create a public GitHub repository named `HospitalManagementSystem`, then push this project to its `main` branch and submit the repository link through the LMS.

