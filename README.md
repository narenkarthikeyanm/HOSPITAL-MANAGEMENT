# Hospital Management System

A small Java 17 console project. Data is kept in memory and is cleared when the
program exits.

## Compile and run

From the project root:

```powershell
javac -d out src\hospital\*.java
java -cp out hospital.Main
```

## Features

- Patient and doctor management
- - Appointment booking with doctor time-slot conflict checks
  - - Patient admission, discharge, and room availability
    - - Bills with consultation, room, and medicine charges
     
      - ## Class overview
     
    - ```text
    Person (abstract)
    ├── Patient
    └── Doctor
    Appointment ── Patient + Doctor
    Admission ──── Patient
    Bill ───────── Patient, implements Billable
    ```
