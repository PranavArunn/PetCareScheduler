# Pet Care Scheduler

A console-based Java application for registering pets, scheduling care appointments, and generating reports for upcoming visits and overdue vet checkups. Data is saved to a file so it persists between runs.

**Made by Pranav Arun**

## Features

- **Register pets** with ID, name, species, age, owner name and contact number (input is validated)
- **Schedule appointments** for existing pets only, with a valid future date and time
- **Save and load data** automatically using Java serialization
- **Display records:**
  - All registered pets
  - All appointments for a specific pet
  - Upcoming appointments for all pets
  - Past appointment history
- **Reports:**
  - Pets with appointments in the next 7 days
  - Pets overdue for a vet visit (no Neutering, Spaying or Dental Scaling in the last 6 months)

## Project Structure

```
PetCareScheduler/
├── PetCareScheduler.java   # Main class: menu, validation, file storage, reports
├── Pet.java                # Pet model (holds its list of appointments)
├── Appointment.java        # Appointment model (type, date, time, optional notes)
├── README.md
└── .gitignore
```

## Requirements

- Java 11 or newer (JDK)

## How to Run

```bash
# Compile
javac PetCareScheduler.java Pet.java Appointment.java

# Run
java PetCareScheduler
```

## Usage

```
=== Pet Care Scheduler ===
1. Register Pets
2. Schedule appointments
3. Store data
4. Display records
5. Generate Reports
6. Save and Exit
```

| Option | What it does |
|--------|--------------|
| 1 | Register a new pet. IDs must be unique. |
| 2 | Add an appointment to an existing pet. |
| 3 | Save all data to `Petappointment.ser`. |
| 4 | Opens the display submenu (all pets, one pet's appointments, upcoming, past). |
| 5 | Prints the upcoming-week and overdue-vet-visit reports. |
| 6 | Saves and exits. If saving fails, the app stays open so no data is lost. |

### Input rules

- **Contact number:** 7 to 15 digits, optional leading `+` (e.g. `+971501234567`)
- **Appointment types:** `Grooming`, `Neutering`, `Spaying`, `Boarding`, `Dental Scaling` (case-sensitive)
- **Date:** `dd/MM/yyyy`, must be a real date and not in the past (e.g. `25/12/2026`)
- **Time:** 24-hour `HH:mm` (e.g. `09:30`). Times earlier than now are only rejected when the date is today.
- **Notes:** optional, press Enter to skip

## Data Storage

Data is stored in `Petappointment.ser` in the folder you run the program from. If the file is corrupted, it is renamed to `Petappointment.ser.bak` and the app starts fresh. These files are excluded from Git by `.gitignore`.

## Concepts Practised

Object-oriented design, collections (`HashMap`, `ArrayList`), `java.time` (`LocalDate`, `LocalTime`), input validation with regex, exception handling, and object serialization.
