
# MediTrack – Clinic & Appointment Management System

## Overview
MediTrack is a modular **Clinic & Appointment Management System** implemented in **Core Java**.  
It demonstrates strong **Low Level Design (LLD)** principles, Object-Oriented Programming concepts, and several classic design patterns.

The system allows clinic administrators to:
- Manage patients and doctors
- Schedule and manage appointments
- Generate bills using configurable billing strategies
- Persist and reload data using CSV files
- Search and view appointment history

This project focuses on demonstrating **clean architecture and Java fundamentals**, without using databases or external frameworks.

---

# Project Architecture

## Package Structure
```
com.airtribe.meditrack
│
├── entity
│   ├── Patient
│   ├── Doctor
│   ├── Appointment
│   ├── Bill
│   └── BillSummary
│
├── services
│   ├── PatientService
│   ├── DoctorService
│   └── AppointmentService
│
├── repository
│   ├── Repository<T>
│   ├── InMemoryRepository<T>
│   ├── PatientRepository
│   ├── DoctorRepository
│   └── AppointmentRepository
│
├── factory
│   ├── BillFactory
│   ├── StandardBillFactory
│   └── EmergencyBillFactory
│
├── strategy
│   ├── BillingStrategy
│   ├── StandardBillingStrategy
│   └── EmergencyBillingStrategy
│
├── util
│   ├── CSVUtil
│   ├── IdGenerator
│   ├── Validator
│   └── DateUtil
│
└── Main
```

---

# Key Features

## Patient Management
- Add patient
- Update patient details
- View patient
- List all patients
- Search patient by name
- Search patient by age range
- View patient appointment history

## Doctor Management
- Add doctor
- Update doctor information
- Update consultation fee
- View doctor
- List all doctors
- Search doctor by name
- Search doctor by specialization
- View doctor schedule

## Appointment Management
- Book appointment
- Confirm appointment
- Cancel appointment
- View all appointments
- View appointments by doctor
- View appointments by patient

## Billing System
- Generate bill for appointment
- View bill
- Billing based on strategy pattern
    - Standard billing
    - Emergency billing

## Search System
- Search patients
- Search doctors
- Search appointments

## Persistence
- Save system data to CSV files
- Load existing data from CSV files
- Automatic save on exit

---

# Design Patterns Used

## Singleton Pattern
**Class:** `IdGenerator`

Purpose:
- Ensures only one instance of the ID generator exists.
- Used to generate unique IDs for:
    - Patients
    - Doctors
    - Appointments
    - Bills

Benefits:
- Global access point
- Avoid duplicate IDs

---

## Factory Pattern
**Classes:**
- `BillFactory`
- `StandardBillFactory`
- `EmergencyBillFactory`

Purpose:
- Responsible for creating `Bill` objects.
- Decouples bill creation from business logic.

Example:
```
Bill bill = factory.createBill(billId, appointment, baseAmount);
```

Benefits:
- Easily add new billing types
- Keeps creation logic centralized

---

## Strategy Pattern
**Classes:**
- `BillingStrategy`
- `StandardBillingStrategy`
- `EmergencyBillingStrategy`

Purpose:
- Encapsulates billing calculation algorithms.
- Allows billing rules to change without modifying the bill class.

Example:
```
strategy.calculate(baseAmount)
```

Benefits:
- Extensible billing logic
- Follows Open/Closed Principle

---

## Repository Pattern

**Classes:**
- `Repository<T>`
- `InMemoryRepository<T>`
- Specific repositories

Purpose:
- Separates data access logic from business logic.
- Allows future replacement of in-memory storage with database storage.

Storage mechanism:
```
HashMap<String, T>
```

Benefits:
- Clean architecture
- Easier testing
- Scalable design

---

# System Workflow

## Application Startup

```
====== MediTrack ======
1. Load saved data
2. Start new session
0. Exit
```

If saved files exist:
- System loads CSV data into repositories.

Otherwise:
- System starts with empty repositories.

---

# Main Menu

```
====== MAIN MENU ======
1. Patient Management
2. Doctor Management
3. Appointment Management
4. Billing
5. Search
6. Save Data
0. Exit
```

Each menu leads to a dedicated sub-menu for operations.

---

# Data Persistence

The system uses **CSV files** to persist data.

Files created:

```
patients.csv
doctors.csv
appointments.csv
```

### Example patients.csv

```
P1,John,30
P2,Alice,25
```

### Example doctors.csv

```
D1,DrSmith,45,CARDIOLOGY,500
```

### Example appointments.csv

```
A1,P1,D1,2026-03-10T10:00,CONFIRMED
```

---

# Auto Save Feature

When the system exits:

```
Unsaved changes detected.
Auto-saving before exit...
```

All repository data is written back to CSV files.

---

# Core OOP Concepts Demonstrated

## Encapsulation
All entity fields are private with getters/setters.

## Inheritance
Example:
```
Person → Patient
Person → Doctor
```

## Polymorphism
Different billing strategies implement the same interface.

## Abstraction
Interfaces define behavior:
- Repository
- BillingStrategy

---

# Technologies Used

- Java 21
- Core Java Collections
- File I/O (BufferedReader / BufferedWriter)
- Java Time API
- CLI Interface
- IntelliJ IDEA

---

# How to Run

## 1. Compile Project

```
javac Main.java
```

## 2. Run Program

```
java Main
```

Or run directly via **IntelliJ IDEA**.

---

# Example Usage

```
Add Patient
Add Doctor
Book Appointment
Confirm Appointment
Generate Bill
View Patient History
Save Data
Exit
```

---

# Learning Outcomes

This project demonstrates understanding of:

- Java OOP
- SOLID principles
- Design patterns
- Repository architecture
- CLI application design
- File persistence
- System design fundamentals

---

# Future Improvements

Possible enhancements:

- Database integration (MySQL/PostgreSQL)
- REST API using Spring Boot
- GUI interface
- Authentication system
- Notification system

---
