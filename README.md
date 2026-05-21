# 🏨 Grand Nile Hotel Management System

A comprehensive, desktop-based **Hotel Management System** built with **Java Swing** and **SQLite**. The system is designed to streamline hotel operations including guest registration, room assignments, services (laundry and food), billing, and staff records management.

This project showcases clean **Object-Oriented Programming (OOP)** principles, modular software architecture, and a database-driven user interface.

---

## 🛠️ Tech Stack & Technologies
* **Language:** Java (JDK 8 or later)
* **Frontend UI:** Java Swing (Desktop GUI)
* **Database:** SQLite
* **Database Driver:** JDBC (SQLite JDBC Driver)

---

## 🏗️ Core OOP Design Principles (16 Classes)
The architecture is designed around the 4 pillars of Object-Oriented Programming:

1. **Abstraction:**
   * Abstract classes like `Person`, `Room`, and `Service` serve as blueprints for the entities, ensuring high modularity and preventing direct instantiation of incomplete models.
2. **Inheritance:**
   * `Guest` and `Staff` extend the abstract `Person` class.
   * `SingleRoom` and `DoubleRoom` extend the abstract `Room` class.
   * `FoodService` and `LaundryService` extend the abstract `Service` class.
3. **Polymorphism:**
   * **Method Overriding:** Custom calculations for room prices and service charges are implemented across inherited subclasses.
   * **Method Overloading:** Implemented multiple constructors and search operations to handle varying input parameters.
4. **Encapsulation:**
   * All entity attributes are private/protected and accessed safely via validated getter and setter methods.

---

## ✨ Features

* **🏨 Guest & Booking Management:** Assign rooms, input guest details, and automatically calculate checkout dates and booking duration.
* **🧹 Add-on Services:** Dynamically request laundry and food services with itemized pricing.
* **💼 Staff Directory:** Register hotel staff and track salaries and hire dates safely stored inside the database.
* **📄 Dynamic Invoicing:** Generates comprehensive real-time invoices detailing room costs, additional services, taxes, and final totals.
* **🔒 Input Validation:** Uses Regular Expressions (Regex) for validating phone numbers, emails, national IDs, and names to prevent incorrect data entry.
* **🗄️ Secure SQLite Database:** Fully integrated JDBC connection utilizing `PreparedStatement` to ensure protection against SQL injection.

---

## 🗃️ Project Structure
```
src/javaapplication1/
│
├── HotelGUI.java          # Main GUI JFrame containing layout, panels, and UI action listeners
├── javaapplication1.java  # Application Entry Point
├── DatabaseManager.java   # Manages Connection, Initialization, & CRUD operations with SQLite
│
├── Person.java            # Abstract class for people
├── Guest.java             # Guest entity extending Person
├── Staff.java             # Staff entity extending Person
│
├── Room.java              # Abstract class for hotel rooms
├── SingleRoom.java        # SingleRoom class extending Room
├── DoubleRoom.java        # DoubleRoom class extending Room
│
├── Service.java           # Abstract class for add-on services
├── FoodService.java       # Food service subclass
├── LaundryService.java    # Laundry service subclass
│
├── Booking.java           # Represents guest reservation details
├── Payment.java           # Represents payment transactions
├── Invoice.java           # Handles calculations and invoice printing formatting
└── Rating.java            # Guest feedback rating entity
```

---

## 🚀 How to Run the Project

### Prerequisites
* **Java Development Kit (JDK):** Version 8 or higher.
* **IDE (Optional):** NetBeans, IntelliJ IDEA, or Eclipse.
* **Database Driver:** `sqlite-jdbc-3.x.x.jar` (included in the classpath dependency).

### Setup and Running:
1. Clone this repository:
   ```bash
   git clone https://github.com/YOUR_USERNAME/Grand-Nile-Hotel.git
   ```
2. Open the project in your IDE (NetBeans is recommended as the `.form` GUI files are built using it).
3. Ensure the SQLite JDBC driver is added to the project libraries.
4. Run the main entry point: `javaapplication1.java` or run the file `HotelGUI.java`.
5. The application will automatically initialize the database `hotel.db` on its first run.
