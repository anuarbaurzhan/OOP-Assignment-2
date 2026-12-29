
# OOP Assignment 2 — Data Abstraction

## Student Information
- **Student:** Anuar Baurzhan
- **Student ID:** 260235
- **Group:** IT-2608
- **Course:** CS 2155 — Object-Oriented Programming (Java)

## Project Overview
This project is a Ticket Management System developed using Java.

The main purpose of this project is to demonstrate Object-Oriented Programming concepts, including:
- Encapsulation
- Abstraction
- Inheritance
- Polymorphism
- Method Overriding
- Composition
- Aggregation
- Exception Handling

## Class Structure

The project consists of eight Java classes:

1. **Ticket** — the main superclass. It contains common ticket information and methods.
2. **ConcertTicket** — a subclass of Ticket that represents concert tickets.
3. **TrainTicket** — a subclass of Ticket that represents train tickets.
4. **VIPConcertTicket** — an extended concert ticket with additional VIP features.
5. **Seat** — represents a seat with a row and seat number.
6. **Customer** — stores customer information, including name and email.
7. **Main** — demonstrates how the ticket system works.
8. **TicketTest** — checks the program using test cases.

## Inheritance Structure

The project uses the following inheritance hierarchy:

- Ticket is the superclass.
- ConcertTicket extends Ticket.
- TrainTicket extends Ticket.
- VIPConcertTicket extends ConcertTicket.

This structure demonstrates direct and indirect inheritance in Java.

Ticket
├── ConcertTicket
│   └── VIPConcertTicket
└── TrainTicket
## Object-Oriented Programming Concepts

### 1. Encapsulation
All class fields are private. Data is accessed through public methods such as getters and setters. This protects the internal data of objects.

### 2. Abstraction
The Ticket class provides common methods such as calculatePrice() and describe(). Subclasses implement their own versions of these methods.

### 3. Inheritance
ConcertTicket and TrainTicket inherit from Ticket. VIPConcertTicket inherits from ConcertTicket.

### 4. Polymorphism
The program uses a Ticket reference to store a VIPConcertTicket object. Overridden methods are called according to the actual object type.

### 5. Method Overriding
Subclasses override methods such as calculatePrice(), describe(), and toString() to provide specialized behavior.

### 6. Composition
Each Ticket object creates and owns its own Seat object. The Seat is created inside the Ticket constructor.

### 7. Aggregation
A Customer object is created independently and passed to ticket objects. The same Customer can be shared by multiple tickets.
## Validation and Exception Handling

The project uses validation to prevent invalid data from being stored in ticket objects.

The program checks:
- Event names cannot be empty.
- Ticket prices cannot be negative.
- Seat row and seat numbers must be valid.
- Customer information must be valid.

If invalid data is provided, the program throws an exception to prevent the creation of an invalid object.
## Testing

The project includes a TicketTest class that checks the functionality of the ticket system.

The tests verify:
- Ticket object creation.
- Ticket price calculation.
- Seat information.
- Customer information.
- Ticket availability.
- Inheritance and polymorphism.
- Validation of invalid data.

**Test Results:**
- Total tests: 10
- Passed: 10
- Failed: 0

All 10 tests passed successfully.
## How to Run

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA or another Java IDE.
3. Make sure the Java Development Kit (JDK) is installed.
4. Open the `Main.java` file.
5. Run the `Main` class to see the ticket system demonstration.

To run the tests, open and run the `TicketTest.java` file.
## Project Structure

```text
oop-assignment2/
├── src/
│   ├── Ticket.java
│   ├── Seat.java
│   ├── Customer.java
│   ├── ConcertTicket.java
│   ├── TrainTicket.java
│   ├── VIPConcertTicket.java
│   ├── Main.java
│   └── TicketTest.java
└── README.md
## AI Usage Disclosure

AI tools were used as an assistant during the development of this project. They helped with understanding OOP concepts, debugging, and improving the project documentation.

The implementation was reviewed and tested by the student.